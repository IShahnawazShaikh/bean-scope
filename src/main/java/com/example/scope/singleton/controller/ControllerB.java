package com.example.scope.singleton.controller;

import com.example.scope.singleton.entity.UserEntity;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class ControllerB {

    @Autowired
    UserEntity user;

    ControllerB() {
        System.out.println("Singleton Controller B has been initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("post construct, Singleton controller B hash : "+ this.hashCode() +" user hash: "+user.hashCode());
    }
}
