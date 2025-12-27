package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Borrow;

public interface BorrowService {

    Borrow addBorrow(Borrow borrow);

    List<Borrow> getAllBorrows();

    Borrow getBorrowById(int id);
}
