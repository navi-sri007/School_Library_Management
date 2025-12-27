package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Fine;

public interface FineService {

    Fine addFine(Fine fine);

    List<Fine> getAllFines();

    Fine getFineById(int id);
}
