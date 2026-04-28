package com.bm.bm.controller;

import com.bm.bm.model.Book;
import com.bm.bm.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookSerivce;

    @GetMapping
    public String list(@RequestParam(name = "keyword", defaultValue = "") String keyword, @RequestParam(name = "sortBy", defaultValue = "title") String sortBy, @RequestParam(name = "dir", defaultValue = "asc") String dir, Model model) {

        List<Book> list = bookSerivce.searchAndSort(keyword, sortBy, dir);

        model.addAttribute("books", list);
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("dir", dir);

        return "book/list";
    }

    @GetMapping("/create")
    public String createFormModel(Model model) {
        model.addAttribute("book", new Book());
        return "book/create";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute Book book, BindingResult result) {
        if (result.hasErrors()) {
            return "book/create";
        }
        bookSerivce.save(book);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String editFormModel(@PathVariable("id") int id, Model model) {
        Book book = bookSerivce.findById(id);
        model.addAttribute("book", book);
        return "book/edit";
    }

    @PostMapping("/edit")
    public String edit(@Valid @ModelAttribute Book book, BindingResult result) {
        if (result.hasErrors()) {
            return "book/edit";
        }
        bookSerivce.update(book);
        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        bookSerivce.delete(id);
        return "redirect:/books";
    }
}
