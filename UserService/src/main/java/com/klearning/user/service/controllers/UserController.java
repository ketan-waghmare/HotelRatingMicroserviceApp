package com.klearning.user.service.controllers;

import com.klearning.user.service.entities.User;
import com.klearning.user.service.services.UserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    //create
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody  User user) {
        User createdUser = userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    //get user by id

    int retryCount =  1;
    @GetMapping("/{userId}")
//    @CircuitBreaker(name = "ratingHotelBreaker", fallbackMethod = "ratingHotelFallback") // circuit breaker when the service is down
//    @Retry(name = "ratingHotelBreaker", fallbackMethod = "ratingHotelFallback") // retry mechanism for max attempts when service is down
    @RateLimiter(name = "userRateLimiter", fallbackMethod = "ratingHotelFallback") // rate limiter for no of times we call the other services within a single refresh window
    public ResponseEntity<User> getSingleUser(@PathVariable String userId) {
        log.info("retry count: {}",retryCount);
        retryCount++;
        User user = userService.getUser(userId);
        return ResponseEntity.ok(user);
    }

    //creating fall back method for circuit breaker


    public ResponseEntity<User> ratingHotelFallback(String userId,Exception ex) {
        log.info("Fallback is executed because service is down : ",ex.getMessage());

        User user = User.builder()
                .email("dummy@gmail.com")
                .name("Dummy")
                .about("This user is created because some service is down")
                .userId("12345")
                .build();
        return new ResponseEntity<>(user,HttpStatus.OK);
    }


    //find all users
    @GetMapping
    public ResponseEntity<List<User>> getAllUser() {
        List<User> allUser = userService.getAllUser();
        return ResponseEntity.ok(allUser);
    }

}
