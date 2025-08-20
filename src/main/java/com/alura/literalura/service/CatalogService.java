package com.alura.literalura.service;

import com.alura.literalura.gutendex.dto.GutendexBookDTO;
import com.alura.literalura.gutendex.dto.GutendexPersonDTO;
import com.alura.literalura.gutendex.dto.GutendexResponse;
import com.alura.literalura.model.Author;
import com.alura.literalura.model.Book;
import com.alura.literalura.repository.AuthorRepository;
import com.alura.literalura.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class CatalogService {

    private final GutendexClient gutendexClient;
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public CatalogService(GutendexClient gutendexClient, BookRepository bookRepository, AuthorRepository authorRepository) {
        this.gutendexClient = gutendexClient;
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional
    public Optional<Book> searchAndSaveByTitle(String titleQuery) {
        GutendexResponse response = gutendexClient.searchBooks(titleQuery);
        if (response == null || response.getResults() == null || response.getResults().isEmpty()) {
            return Optional.empty();
        }

        GutendexBookDTO dto = response.getResults().get(0);

        if (bookRepository.existsByTitleIgnoreCase(dto.getTitle())) {
            return bookRepository.findByTitleIgnoreCase(dto.getTitle());
        }

        String lang = dto.getLanguages() != null && !dto.getLanguages().isEmpty()
                ? dto.getLanguages().get(0).toUpperCase(Locale.ROOT)
                : null;

        Book book = new Book(dto.getTitle(), lang, dto.getDownloadCount());
        Set<Author> authors = new HashSet<>();

        if (dto.getAuthors() != null) {
            for (GutendexPersonDTO p : dto.getAuthors()) {
                String[] parts = parseAuthorName(p.getName());
                String lastName = parts[0];
                String firstName = parts[1];

                Author author = authorRepository.findByNames(lastName, firstName)
                        .orElseGet(() -> new Author(lastName, firstName, p.getBirthYear(), p.getDeathYear()));

                authors.add(author);
            }
        }

        authors = new HashSet<>(authorRepository.saveAll(authors));
        book.setAuthors(authors);

        Book saved = bookRepository.save(book);
        for (Author a : authors) {
            a.getBooks().add(saved);
        }
        authorRepository.saveAll(authors);

        return Optional.of(saved);
    }

    public List<Book> listAllBooks() {
        return bookRepository.findAll();
    }

    public List<Author> listAllAuthors() {
        return authorRepository.findAll().stream()
                .sorted(Comparator.comparing(Author::getLastName).thenComparing(Author::getFirstName))
                .toList();
    }

    public Set<Author> listAuthorsAliveIn(int year) {
        return authorRepository.findAuthorsAliveIn(year);
    }

    public List<Book> listBooksByLanguage(String langCode) {
        return bookRepository.findByLanguageIgnoreCase(langCode);
    }

    private String[] parseAuthorName(String raw) {
        if (raw == null || raw.isBlank()) return new String[]{"Desconocido", ""};
        if (raw.contains(",")) {
            String[] parts = raw.split(",", 2);
            return new String[]{parts[0].trim(), parts.length > 1 ? parts[1].trim() : ""};
        } else {
            int idx = raw.lastIndexOf(' ');
            if (idx > 0) {
                return new String[]{raw.substring(idx + 1).trim(), raw.substring(0, idx).trim()};
            }
            return new String[]{raw.trim(), ""};
        }
    }
}
