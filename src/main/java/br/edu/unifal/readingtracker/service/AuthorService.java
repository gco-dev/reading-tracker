package br.edu.unifal.readingtracker.service;

import br.edu.unifal.readingtracker.domain.Author;
import br.edu.unifal.readingtracker.domain.Book;
import br.edu.unifal.readingtracker.domain.Country;
import br.edu.unifal.readingtracker.dto.AuthorRequestDTO;
import br.edu.unifal.readingtracker.repository.AuthorRepository;
import br.edu.unifal.readingtracker.repository.BookRepository;
import br.edu.unifal.readingtracker.repository.CountryRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final CountryRepository countryRepository;

    public AuthorService(
            AuthorRepository authorRepository,
            BookRepository bookRepository,
            CountryRepository countryRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.countryRepository = countryRepository;
    }

    public List<Author> findAll() {
        return authorRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));
    }

    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Author not found with ID: " + id));
    }

    @Transactional
    public Author create(AuthorRequestDTO dto) {
        validateDuplicateName(dto.getName(), null);

        Country country = resolveCountry(dto.getCountryId());

        Author author = new Author();
        author.setName(dto.getName().trim());
        author.setCountry(country);

        return authorRepository.save(author);
    }

    @Transactional
    public Author update(Long id, AuthorRequestDTO dto) {
        Author author = findById(id);

        validateDuplicateName(dto.getName(), id);

        Country country = resolveCountry(dto.getCountryId());

        author.setName(dto.getName().trim());
        author.setCountry(country);

        return authorRepository.save(author);
    }

    @Transactional
    public void delete(Long id) {
        Author author = findById(id);

        List<Book> linkedBooks = bookRepository.findByAuthorsId(id);
        if (!linkedBooks.isEmpty()) {
            String bookTitles = linkedBooks.stream()
                    .map(Book::getTitle)
                    .collect(Collectors.joining(", "));

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete author: Author is associated with " + linkedBooks.size() + " book(s): " + bookTitles);
        }

        authorRepository.delete(author);
    }

    private Country resolveCountry(Long countryId) {
        if (countryId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Country not found with ID: null");
        }

        return countryRepository.findById(countryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Country not found with ID: " + countryId));
    }

    private void validateDuplicateName(String name, Long excludeId) {
        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Author name must not be blank.");
        }

        String normalizedName = name.trim();
        boolean exists = authorRepository.findAll().stream()
                .anyMatch(existing -> (excludeId == null || !existing.getId().equals(excludeId))
                        && existing.getName() != null
                        && existing.getName().trim().equalsIgnoreCase(normalizedName));

        if (exists) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An author with the name '" + normalizedName + "' already exists.");
        }
    }
}