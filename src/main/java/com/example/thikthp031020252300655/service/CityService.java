package com.example.thikthp031020252300655.service;
import com.example.thikthp031020252300655.model.City;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CityService {
    List<City> findAll();
    City findById(long id);
    City save(City city);
    void deleteById(long id);
}
