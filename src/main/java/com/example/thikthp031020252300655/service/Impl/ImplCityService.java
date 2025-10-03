package com.example.thikthp031020252300655.service.Impl;

import com.example.thikthp031020252300655.model.City;
import com.example.thikthp031020252300655.repository.CityRepository;
import com.example.thikthp031020252300655.service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplCityService implements CityService {

    @Autowired
    private CityRepository cityRepository;

    @Override
    public List<City> findAll() {
        return cityRepository.findAll();
    }

    @Override
    public City findById(long id) {
        return cityRepository.findById(id).orElse(null);
    }

    @Override
    public City save(City city) {
        return cityRepository.save(city);
    }

    @Override
    public void deleteById(long id) {
        cityRepository.deleteById(id);
    }
}
