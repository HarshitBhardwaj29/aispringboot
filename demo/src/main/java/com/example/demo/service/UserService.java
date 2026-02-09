package com.example.demo.service;

import com.example.demo.model.UserModel;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository repository;
    public UserService(UserRepository repository){this.repository=repository;}

    public UserModel addRequest(UserModel userModel){
        String response="This is response";
        userModel.setResponse(response);
        return repository.save(userModel);
    }



}
