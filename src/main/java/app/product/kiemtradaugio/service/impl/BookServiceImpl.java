package app.product.kiemtradaugio.service.impl;

import app.product.kiemtradaugio.exception.BookNotFoundException;
import app.product.kiemtradaugio.model.entity.Book;
import app.product.kiemtradaugio.repository.BookRepository;
import app.product.kiemtradaugio.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class BookServiceImpl implements BookService {
    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<Book> getAll() {
        log.debug("Fetching all books from database");
        List<Book> books = bookRepository.findAll();
        log.info("Successfully fetched {} books", books.size());
        return books;
    }

    @Override
    public Book getById(Long id) {
        log.debug("Fetching book with ID: {}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book with ID {} not found", id);
                    return new BookNotFoundException("Không tìm thấy sách với ID: " + id);
                });
        log.info("Successfully fetched book with ID: {}", id);
        return book;
    }

    @Override
    public Book addBook(Book book) {
        log.debug("Adding new book: {}", book);
        Book savedBook = bookRepository.save(book);
        log.info("Book successfully added with ID: {}", savedBook.getId());
        return savedBook;
    }

    @Override
    public Book updateBook(Long id, Book book) {
        log.debug("Updating book with ID: {} with data: {}", id, book);
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book with ID {} not found for update", id);
                    return new BookNotFoundException("Không tìm thấy sách với ID: " + id);
                });

        if (book.getTitle() != null) {
            existingBook.setTitle(book.getTitle());
        }
        if (book.getAuthor() != null) {
            existingBook.setAuthor(book.getAuthor());
        }
        if (book.getCategory() != null) {
            existingBook.setCategory(book.getCategory());
        }
        if (book.getQuantity() != null) {
            existingBook.setQuantity(book.getQuantity());
        }

        Book updatedBook = bookRepository.save(existingBook);
        log.info("Book with ID {} successfully updated", id);
        return updatedBook;
    }

    @Override
    public void deleteBook(Long id) {
        log.debug("Deleting book with ID: {}", id);
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book with ID {} not found for deletion", id);
                    return new BookNotFoundException("Không tìm thấy sách với ID: " + id);
                });
        bookRepository.delete(existingBook);
        log.info("Book with ID {} successfully deleted", id);
    }

    @Override
    public void initData() {
        Book testBook1 = Book.builder()
                            .title("Java Programming")
                            .author("John Doe")
                            .category("Technology")
                            .quantity(5)
                            .build();
        Book testBook2 = Book.builder()
                            .title("Spring Boot Guide")
                            .author("Jane Smith")
                            .category("Technology")
                            .quantity(3)
                            .build();
        bookRepository.save(testBook1);
        bookRepository.save(testBook2);
    }
}
