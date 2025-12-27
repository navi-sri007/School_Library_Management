package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowRepo repo;

    public Borrow addBorrow(Borrow borrow) {
        return repo.save(borrow);
    }

    public List<Borrow> getAllBorrows() {
        return repo.findAll();
    }

    public Borrow getBorrowById(int id) {
        return repo.findById(id).orElse(null);
    }
}
