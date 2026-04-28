package com.bm.bm.service;
import com.bm.bm.model.Book;
import java.util.*;
import com.bm.bm.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public Book findById(int id) {
        return repo.findById(id);
    }

    public void save(Book book) {
        repo.save(book);
    }

    public void update(Book book) {
        repo.update(book);
    }

    public void delete(int id) {
        repo.delete(id);
    }

    public List<Book> searchAndSort(String keyword, String sortBy, String dir) {

        List<Book> list = repo.findAll();

        if (keyword != null && !keyword.isEmpty()) {
            String key = keyword.toLowerCase();
            list = list.stream()
                    .filter(b -> b.getTitle().toLowerCase().contains(key)
                            || b.getAuthor().toLowerCase().contains(key))
                    .toList();
        }

        Comparator<Book> cmp = Comparator.comparing(Book::getTitle);

        if ("price".equals(sortBy)) {
            cmp = Comparator.comparing(Book::getPrice);
        } else if ("publicationYear".equals(sortBy)) {
            cmp = Comparator.comparing(Book::getPublicationYear);
        }

        if ("desc".equals(dir)) {
            cmp = cmp.reversed();
        }

        return list.stream().sorted(cmp).toList();
    }
}