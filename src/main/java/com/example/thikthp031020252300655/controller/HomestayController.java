package com.example.thikthp031020252300655.controller;
import com.example.thikthp031020252300655.dto.HomestayDTO;
import com.example.thikthp031020252300655.model.City;
import com.example.thikthp031020252300655.model.Homestay;
import com.example.thikthp031020252300655.service.CityService;
import com.example.thikthp031020252300655.service.HomestayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/homestays")
public class HomestayController {

    @Autowired
    private HomestayService homestayService;

    @Autowired
    private CityService cityService;

    @GetMapping
    public List<HomestayDTO> getAll() {
        return homestayService.findAll()
                .stream()
                .map(HomestayDTO::new)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Homestay> getHomestayById(@PathVariable int id) {
        Homestay homestay = homestayService.findById(id);
        if (homestay == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(homestay, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Homestay> createHomestay(@RequestBody Homestay homestay) {
        Homestay newHomestay = homestayService.save(homestay);
        return new ResponseEntity<>(newHomestay, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public HomestayDTO update(@PathVariable int id, @RequestBody HomestayDTO dto) {
        Homestay h = homestayService.findById(id);
        h.setName(dto.getName());
        h.setDescription(dto.getDescription());
        h.setPrice(dto.getPrice());
        h.setRooms(dto.getRooms());
        h.setBathrooms(dto.getBathrooms());

        if (dto.getCityId() != null) {
            City city = cityService.findById(dto.getCityId());
            h.setCity(city);
        }

        Homestay saved = homestayService.save(h);
        return new HomestayDTO(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHomestay(@PathVariable int id) {
        homestayService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

