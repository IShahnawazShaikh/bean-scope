package com.example.scope.request.entity;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class RequestStudent {

    @Autowired
    RequestUserEntity user;

    RequestStudent() {
      System.out.println("Request Student has been created");
    }

    @PostConstruct
    public void init() {
        System.out.println("Post Construct in Request Student, Request Student hash: "+this.hashCode() +" Request User hash: "+user.hashCode());
    }
}
