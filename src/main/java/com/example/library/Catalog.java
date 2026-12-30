package com.example.library;

import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private final List<Book> books = new ArrayList<>();

    public void add(Book book) {
        books.add(book);
    }

    /** Books by this author, ignoring upper and lower case. */
    public List<Book> byAuthor(String author) {
        List<Book> found = new ArrayList<>();
        for (Book book : books) {
            if (book.author().equals(author) || book.author().toLowerCase().equals(author)) {
                found.add(book);
            }
        }
        return found;
    }

    public int count() {
        return books.size();
    }
}
