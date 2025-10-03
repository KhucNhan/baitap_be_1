package com.example.thikthp031020252300655.service.Impl;

import com.example.thikthp031020252300655.model.Homestay;
import com.example.thikthp031020252300655.repository.HomestayRepository;
import com.example.thikthp031020252300655.service.HomestayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplHomestayService implements HomestayService {

    @Autowired
    private HomestayRepository homestayRepository;

    @Override
    public List<Homestay> findAll() {
        return homestayRepository.findAll();
    }

    @Override
    public Homestay findById(int id) {
        return homestayRepository.findById(id).orElse(null);
    }

    @Override
    public Homestay save(Homestay homestay) {
        return homestayRepository.save(homestay);
    }

    @Override
    public void deleteById(int id) {
        homestayRepository.deleteById(id);
    }
}

