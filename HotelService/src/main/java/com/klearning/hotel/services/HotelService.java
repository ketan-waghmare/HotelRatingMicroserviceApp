package com.klearning.hotel.services;

import com.klearning.hotel.entities.Hotel;
import org.springframework.stereotype.Service;

import java.util.List;


public interface HotelService {

    // create
    Hotel createHotel(Hotel hotel);

    //get all hotels
    List<Hotel> getAll();

    // get hotel by id
    Hotel getHotel(String id);
}
