package app.product.kiemtradaugio.service;

import app.product.kiemtradaugio.model.entity.Book;

import java.util.List;

public interface BookService {
	List<Book> getAll();
	Book getById(Long id);
	Book addBook(Book book);
	Book updateBook(Long id, Book book);
	void deleteBook(Long id);
	void initData();
}
