package com.bm.bm.repository;

import com.bm.bm.model.Book;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BookRepository {

    private final Map<Integer, Book> db = new LinkedHashMap<>();
    private int currentId = 0;

    public List<Book> findAll() {
        return new ArrayList<>(db.values());
    }

    public Book findById(int id) {
        return db.get(id);
    }

    public void save(Book book) {
        book.setId(++currentId);
        db.put(book.getId(), book);
    }

    public void update(Book book) {
        db.put(book.getId(), book);
    }

    public void delete(int id) {
        db.remove(id);
    }
}
