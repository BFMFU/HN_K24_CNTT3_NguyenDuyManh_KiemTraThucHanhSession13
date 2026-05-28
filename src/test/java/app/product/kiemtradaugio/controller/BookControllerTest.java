package app.product.kiemtradaugio.controller;

import app.product.kiemtradaugio.exception.BookNotFoundException;
import app.product.kiemtradaugio.model.entity.Book;
import app.product.kiemtradaugio.service.BookService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    private Book testBook1;
    private Book testBook2;

    @BeforeEach
    public void setUp() {
        testBook1 = Book.builder()
                .id(1L)
                .title("Java Programming")
                .author("John Doe")
                .category("Technology")
                .quantity(5)
                .build();

        testBook2 = Book.builder()
                .id(2L)
                .title("Spring Boot Guide")
                .author("Jane Smith")
                .category("Technology")
                .quantity(3)
                .build();
    }

    @Test
    public void testGetAllBooks_success() throws Exception {
        List<Book> books = Arrays.asList(testBook1, testBook2);
        when(bookService.getAll()).thenReturn(books);

        mockMvc.perform(get("/api/v1/books"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].title", is("Java Programming")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].title", is("Spring Boot Guide")));

        verify(bookService, times(1)).getAll();
    }
    @Test
    public void testGetBookById_found() throws Exception {
        when(bookService.getById(1L)).thenReturn(testBook1);
        mockMvc.perform(get("/api/v1/books/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.title", is("Java Programming")))
                .andExpect(jsonPath("$.author", is("John Doe")))
                .andExpect(jsonPath("$.category", is("Technology")))
                .andExpect(jsonPath("$.quantity", is(5)));

        verify(bookService, times(1)).getById(1L);
    }

    @Test
    public void testGetBookById_notFound() throws Exception {

        when(bookService.getById(999L))
                .thenThrow(new BookNotFoundException("Không tìm thấy sách với ID: 999"));

        mockMvc.perform(get("/api/v1/books/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", containsString("Không tìm thấy sách với ID: 999")))
                .andExpect(jsonPath("$.timestamp").exists());

        verify(bookService, times(1)).getById(999L);
    }

    @Test
    public void testAddBook_success() throws Exception {
        Book newBook = Book.builder()
                .title("New Book")
                .author("New Author")
                .category("New Category")
                .quantity(10)
                .build();

        Book savedBook = Book.builder()
                .id(3L)
                .title("New Book")
                .author("New Author")
                .category("New Category")
                .quantity(10)
                .build();

        when(bookService.addBook(any(Book.class))).thenReturn(savedBook);

        mockMvc.perform(post("/api/v1/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newBook)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(3)))
                .andExpect(jsonPath("$.title", is("New Book")))
                .andExpect(jsonPath("$.author", is("New Author")))
                .andExpect(jsonPath("$.category", is("New Category")))
                .andExpect(jsonPath("$.quantity", is(10)));

        verify(bookService, times(1)).addBook(any(Book.class));
    }

}

