package com.bookstore;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BookApp {

    public static void main(String[] args) {

        BookStore bookStore = new BookStore();

        System.out.println("Welcome to Book Store");

        System.out.println("All Available Books:");
        bookStore.displayAllBooks();

        System.out.println("\nBooks under $40:");
        List<Book> priceFilter = bookStore.filterByMaxPrice(40);
        priceFilter.forEach(System.out::println);

        System.out.println("\n Sorting books by Year:");
        Map<Integer, List<Book>> yearFilter = bookStore.filterByYear();
        yearFilter.forEach((year,books) -> System.out.println(year+ ": "+ books));


        System.out.println("\nSearching for 'Jurassic Park':");
        Optional<Book> book = bookStore.searchByTitle("Jurassic Park");
        book.ifPresent(System.out::println);
    }
}
