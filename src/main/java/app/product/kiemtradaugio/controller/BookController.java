package app.product.kiemtradaugio.controller;

import app.product.kiemtradaugio.model.entity.Book;
import app.product.kiemtradaugio.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
	@Autowired
	private BookService bookService;
	@GetMapping
	public List<Book> getAllBooks() {
		bookService.initData();
		return bookService.getAll();
	}
	@GetMapping("{id}")
	public ResponseEntity<Book> getById(@PathVariable Long id) {
		return ResponseEntity.ok(bookService.getById(id));
	}
	@PostMapping
	public ResponseEntity<Book> addBook(@RequestBody Book book) {
		return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(book));
	}
	@PutMapping("{id}")
	public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
		return ResponseEntity.ok(bookService.updateBook(id, book));
	}
	@PatchMapping("{id}")
	public ResponseEntity<Book> patchBook(@PathVariable Long id, @RequestBody Book book) {
		return ResponseEntity.ok(bookService.updateBook(id, book));
	}
	@DeleteMapping("{id}")
	public ResponseEntity<Book> deleteBook(@PathVariable Long id) {
		bookService.deleteBook(id);
	    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
}
