package com.example.thikthp031020252300655.dto;

import com.example.thikthp031020252300655.model.Homestay;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HomestayDTO {
    private int id;
    private String name;
    private int rooms;
    private double price;
    private int bathrooms;
    private String description;
    private Integer cityId;
    private String cityName;

    public HomestayDTO(Homestay h) {
        this.id = h.getId();
        this.name = h.getName();
        this.rooms = h.getRooms();
        this.price = h.getPrice();
        this.bathrooms = h.getBathrooms();
        this.description = h.getDescription();
        if (h.getCity() != null) {
            this.cityId = h.getCity().getId();
            this.cityName = h.getCity().getName();
        } else {
            this.cityId = null;
            this.cityName = "Unknown City";
        }
    }
}


