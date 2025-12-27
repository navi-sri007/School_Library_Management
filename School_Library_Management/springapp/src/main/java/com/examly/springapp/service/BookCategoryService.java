package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.examly.springapp.model.BookCategory;

public interface BookCategoryService {

    BookCategory addBookCategory(BookCategory bookCategory);

    List<BookCategory> getAllBookCategories();

    BookCategory getBookCategoryById(int id);

    BookCategory updateBookCategory(int id, BookCategory bookCategory);

    Page<BookCategory> getBookCategoriesWithPagination(int page, int size);
}
