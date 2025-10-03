package com.example.thikthp031020252300655.repository;

import com.example.thikthp031020252300655.model.City;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Integer> {
}
