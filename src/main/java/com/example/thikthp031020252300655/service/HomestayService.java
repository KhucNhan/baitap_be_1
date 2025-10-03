package com.example.thikthp031020252300655.service;

import com.example.thikthp031020252300655.model.Homestay;

import java.util.List;

public interface HomestayService {
    List<Homestay> findAll();
    Homestay findById(int id);
    Homestay save(Homestay homestay);
    void deleteById(int id);
}
