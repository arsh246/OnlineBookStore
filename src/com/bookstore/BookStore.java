package com.bookstore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class BookStore {


    private List<Book> books;

    public BookStore() {
        books = new ArrayList<>();
        books.add(new Book("Java Programming", "Lo", 39.99, LocalDate.of(2021, 1, 15)));
        books.add(new Book("Learning Java 8", "So", 49.99, LocalDate.of(2020, 5, 10)));
        books.add(new Book("Advanced Java", "Mo", 59.99, LocalDate.of(2021, 8, 20)));
        books.add(new Book("Spring Framework", "Ro", 29.99, LocalDate.of(2019, 11, 30)));
        books.add(new Book("Jurassic Park","Arsh",40.00, LocalDate.of(2021, 5, 27)));

    }

    public List<Book> filterByMaxPrice(double maxPrice) {
        return books.stream().filter(book -> book.getPrice()<=maxPrice)
                .collect(Collectors.toList());
    }

    public Map<Integer,List<Book>> filterByYear() {
        return books.stream()
                .collect(Collectors.groupingBy(book -> book.getPublishDate().getYear()));
    }

    public Optional<Book> searchByTitle(String title) {
        return books.stream().filter(book -> book.getTitle().equalsIgnoreCase(title)).findFirst();
    }

    public void displayAllBooks() {
        books.forEach(System.out::println);
    }


}
