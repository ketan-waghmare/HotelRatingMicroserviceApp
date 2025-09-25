package com.klearning.user.service.services.Impl;

import com.klearning.user.service.entities.Hotel;
import com.klearning.user.service.entities.Rating;
import com.klearning.user.service.entities.User;
import com.klearning.user.service.exceptions.ResourceNotFoundException;
import com.klearning.user.service.external.services.HotelService;
import com.klearning.user.service.repository.UserRepository;
import com.klearning.user.service.services.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    @Override
    public User saveUser(User user) {
        //create unique userId and store id
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with given id not found"));
        Rating[] ratings = restTemplate.getForObject("http://RATINGSERVICE/ratings/users/"+user.getUserId(), Rating[].class);

        List<Rating> ratingList = Arrays.stream(ratings).map(rating -> {
            Hotel hotel = hotelService.getHotel(rating.getHotelId());
           rating.setHotel(hotel);
            return rating;
        }).toList();

        user.setRatings(ratingList);
        return user;
    }

    @Override
    public Boolean deleteUser(String userId) {
        return null;
    }
}
