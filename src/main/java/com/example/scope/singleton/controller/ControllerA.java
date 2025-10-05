package com.example.scope.singleton.controller;

import com.example.scope.singleton.entity.UserEntity;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerA {

    @Autowired
    UserEntity user;

    ControllerA() {
        System.out.println("Singleton Controller A has been initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("post construct, Singleton controller A hash : "+ this.hashCode() +" user hash: "+user.hashCode());
    }
}
