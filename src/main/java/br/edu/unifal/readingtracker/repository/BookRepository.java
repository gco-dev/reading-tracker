package br.edu.unifal.readingtracker.repository;

import br.edu.unifal.readingtracker.domain.Book;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthorsId(Long id);
}