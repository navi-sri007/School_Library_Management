package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepo repo;

    public BookCategory addBookCategory(BookCategory bookCategory) {
        return repo.save(bookCategory);
    }

    public List<BookCategory> getAllBookCategories() {
        return repo.findAll();
    }

    public BookCategory getBookCategoryById(int id) {
        return repo.findById(id).orElse(null);
    }

    public BookCategory updateBookCategory(int id, BookCategory bookCategory) {
        BookCategory old = repo.findById(id).orElse(null);
        if (old != null) {
            old.setCategoryName(bookCategory.getCategoryName());
            return repo.save(old);
        }
        return null;
    }

    public Page<BookCategory> getBookCategoriesWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("categoryId"));
        return repo.findAll(pageable);
    }
}
