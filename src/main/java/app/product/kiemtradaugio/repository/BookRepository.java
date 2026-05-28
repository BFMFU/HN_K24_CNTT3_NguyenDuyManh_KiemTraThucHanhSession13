package app.product.kiemtradaugio.repository;

import app.product.kiemtradaugio.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

}
