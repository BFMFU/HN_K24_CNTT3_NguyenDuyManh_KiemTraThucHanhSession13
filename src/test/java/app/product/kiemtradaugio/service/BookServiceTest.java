package app.product.kiemtradaugio.service;

import app.product.kiemtradaugio.exception.BookNotFoundException;
import app.product.kiemtradaugio.model.entity.Book;
import app.product.kiemtradaugio.repository.BookRepository;
import app.product.kiemtradaugio.service.impl.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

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
    public void testGetAllBooks_returnList() {
        List<Book> expectedBooks = Arrays.asList(testBook1, testBook2);
        when(bookRepository.findAll()).thenReturn(expectedBooks);

        List<Book> result = bookService.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(testBook1.getTitle(), result.get(0).getTitle());
        assertEquals(testBook2.getTitle(), result.get(1).getTitle());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    public void testGetBookById_found() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook1));

        Book result = bookService.getById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Java Programming", result.getTitle());
        verify(bookRepository, times(1)).findById(1L);
    }
    @Test
    public void testGetBookById_notFound() {
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> {
            bookService.getById(999L);
        });
        verify(bookRepository, times(1)).findById(999L);
    }

    @Test
    public void testCreateBook_success() {
        // Arrange
        Book newBook = Book.builder()
                .title("New Book")
                .author("Author Name")
                .category("Category")
                .quantity(10)
                .build();

        Book savedBook = Book.builder()
                .id(3L)
                .title("New Book")
                .author("Author Name")
                .category("Category")
                .quantity(10)
                .build();

        when(bookRepository.save(newBook)).thenReturn(savedBook);

        Book result = bookService.addBook(newBook);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("New Book", result.getTitle());
        verify(bookRepository, times(1)).save(newBook);
    }

    @Test
    public void testDeleteBook_notFound() {
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> {
            bookService.deleteBook(999L);
        });

        verify(bookRepository, never()).delete(any());
    }


}

