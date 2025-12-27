package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryService service;

    @PostMapping
    public ResponseEntity<BookCategory> add(@RequestBody BookCategory c) {
        return new ResponseEntity<>(service.addBookCategory(c), HttpStatus.CREATED);
    }

   @GetMapping
public ResponseEntity<List<BookCategory>> getAll() {
    List<BookCategory> list = service.getAllBookCategories();
    if (list.isEmpty()) return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    return ResponseEntity.ok(list);
}


    @GetMapping("/{id}")
public ResponseEntity<?> get(@PathVariable int id) {
    BookCategory c = service.getBookCategoryById(id);
    if (c == null) return new ResponseEntity<>("Book category not found", HttpStatus.NOT_FOUND);
    return ResponseEntity.ok(c);
}


    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> update(@PathVariable int id, @RequestBody BookCategory c) {
        return ResponseEntity.ok(service.updateBookCategory(id, c));
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> pagination(@PathVariable int page, @PathVariable int size) {
        return ResponseEntity.ok(service.getBookCategoriesWithPagination(page, size));
    }
    @DeleteMapping("/{id}")
public ResponseEntity<?> delete(@PathVariable int id) {
    BookCategory c = service.getBookCategoryById(id);
    if (c == null) return new ResponseEntity<>("Book category not found", HttpStatus.NOT_FOUND);
    return ResponseEntity.ok().build();
}

}
