package com.alura.literalura.repository;

import com.alura.literalura.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.Set;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    @Query("""

           SELECT a FROM Author a
           WHERE (:year IS NULL OR ( (a.birthYear IS NULL OR a.birthYear <= :year)
                                  AND (a.deathYear IS NULL OR a.deathYear >= :year) ))
           ORDER BY a.lastName, a.firstName
           """)
    Set<Author> findAuthorsAliveIn(Integer year);

    @Query("SELECT a FROM Author a WHERE lower(a.lastName)=lower(:lastName) AND lower(a.firstName)=lower(:firstName)")
    Optional<Author> findByNames(String lastName, String firstName);
}
