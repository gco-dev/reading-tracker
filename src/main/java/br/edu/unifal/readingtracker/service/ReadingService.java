package br.edu.unifal.readingtracker.service;

import br.edu.unifal.readingtracker.domain.Book;
import br.edu.unifal.readingtracker.domain.Reading;
import br.edu.unifal.readingtracker.dto.ReadingRequestDTO;
import br.edu.unifal.readingtracker.repository.BookRepository;
import br.edu.unifal.readingtracker.repository.ReadingRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class ReadingService {

    private final ReadingRepository readingRepository;
    private final BookRepository bookRepository;

    public ReadingService(ReadingRepository readingRepository, BookRepository bookRepository) {
        this.readingRepository = readingRepository;
        this.bookRepository = bookRepository;
    }

    public List<Reading> findAll() {
        return readingRepository.findAll();
    }

    @Transactional
    public Reading createOrUpdate(ReadingRequestDTO dto) {
        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Book not found with ID: " + dto.getBookId()));

        if (dto.getYearRead() != null && book.getPublicationYear() != null
                && dto.getYearRead() < book.getPublicationYear()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Year read (" + dto.getYearRead() + ") cannot be earlier than publication year ("
                            + book.getPublicationYear() + ").");
        }

        Reading reading;
        if (dto.getId() != null) {
            reading = readingRepository.findById(dto.getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Reading record not found with ID: " + dto.getId()));
        } else {
            reading = new Reading();
        }

        reading.setBook(book);
        reading.setStatus(dto.getStatus());
        reading.setYearRead(dto.getYearRead());
        reading.setGrade(dto.getGrade());

        return readingRepository.save(reading);
    }

    @Transactional
    public void delete(Long id) {
        if (!readingRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Reading record not found with ID: " + id);
        }
        readingRepository.deleteById(id);
    }
}