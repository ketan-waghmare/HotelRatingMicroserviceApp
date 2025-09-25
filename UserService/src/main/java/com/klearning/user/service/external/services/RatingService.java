package com.klearning.user.service.external.services;

import com.klearning.user.service.entities.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@FeignClient(name = "RATINGSERVICE")
public interface RatingService {

    //get rating
    @GetMapping("/ratings")
    List<Rating> getRatings();

    //post rating
    @PostMapping("/ratings")
    Rating createRating(Rating values);

    //update and delete when implements

   /* // (put) edit rating
    @PutMapping("/ratings/{ratingId}")
    Rating updateRating(@PathVariable ("ratingId") String ratingId , Rating values);

    //delete rating
    @DeleteMapping("/ratings/{ratingId}")
    public void deleteRating(@PathVariable("ratingId") String ratingId);*/

}
