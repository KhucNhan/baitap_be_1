package com.example.thikthp031020252300655.controller;
import com.example.thikthp031020252300655.dto.HomestayDTO;
import com.example.thikthp031020252300655.model.Homestay;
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
    public ResponseEntity<Homestay> updateHomestay(@PathVariable int id, @RequestBody Homestay homestay) {
        homestay.setId(id);
        Homestay updatedHomestay = homestayService.save(homestay);
        return new ResponseEntity<>(updatedHomestay, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHomestay(@PathVariable int id) {
        homestayService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

