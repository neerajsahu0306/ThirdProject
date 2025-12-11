package org;

import jakarta.persistence.*;

import java.util.Objects;

@Entity()
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "noOfPages")
    private int noOfPages;

    @Column(name = "price")
    private int price;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "authorId", referencedColumnName = "id")
    Author author;

    public Book() {
    }

    public Book(int id, String name, int noOfPages, int price, Author author) {
        this.id = id;
        this.name = name;
        this.noOfPages = noOfPages;
        this.price = price;
        this.author = author;
    }

    public Book(String name, int noOfPages, int price, Author author) {
        this.name = name;
        this.noOfPages = noOfPages;
        this.price = price;
        this.author = author;
    }

    public Book(String name, int noOfPages, int price) {
        this.name = name;
        this.noOfPages = noOfPages;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNoOfPages() {
        return noOfPages;
    }

    public void setNoOfPages(int noOfPages) {
        this.noOfPages = noOfPages;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return id == book.id && noOfPages == book.noOfPages && price == book.price && Objects.equals(name, book.name) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, noOfPages, price, author);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", noOfPages=" + noOfPages +
                ", price=" + price +
                ", author=" + author +
                '}';
    }
}
