package com.alura.literalura.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "authors", uniqueConstraints = {
        @UniqueConstraint(name = "uk_author_name", columnNames = {"last_name", "first_name"})
})
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="last_name", nullable = false)
    private String lastName;

    @Column(name="first_name", nullable = false)
    private String firstName;

    @Column(name="birth_year")
    private Integer birthYear;

    @Column(name="death_year")
    private Integer deathYear;

    @ManyToMany(mappedBy = "authors", fetch = FetchType.LAZY)
    private Set<Book> books = new HashSet<>();

    public Author() {}

    public Author(String lastName, String firstName, Integer birthYear, Integer deathYear) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthYear = birthYear;
        this.deathYear = deathYear;
    }

    public Long getId() { return id; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public Integer getBirthYear() { return birthYear; }
    public void setBirthYear(Integer birthYear) { this.birthYear = birthYear; }

    public Integer getDeathYear() { return deathYear; }
    public void setDeathYear(Integer deathYear) { this.deathYear = deathYear; }

    public Set<Book> getBooks() { return books; }
    public void setBooks(Set<Book> books) { this.books = books; }

    @Override
    public String toString() {
        String dates = (birthYear != null ? birthYear : "?") + " - " + (deathYear != null ? deathYear : "?");
        return lastName + ", " + firstName + " (" + dates + ")";
    }
}
