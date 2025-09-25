package com.klearning.user.service.services;

import com.klearning.user.service.entities.User;

import java.util.List;

public interface UserService {
    // user operations


    //create
    User saveUser(User user);

    //get all user
    List<User> getAllUser();

    //get user by id
    User getUser(String userId);

    //delete
    Boolean deleteUser(String userId);
}
