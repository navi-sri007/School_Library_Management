package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;

@Service
public class FineServiceImpl implements FineService {

    @Autowired
    private FineRepo repo;

    public Fine addFine(Fine fine) {
        return repo.save(fine);
    }

    public List<Fine> getAllFines() {
        return repo.findAll();
    }

    public Fine getFineById(int id) {
        return repo.findById(id).orElse(null);
    }
}
