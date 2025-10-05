package com.example.scope.request.entity;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("request")
@Component
public class RequestUserEntity {

    RequestUserEntity() {
        System.out.println("Request User has been created");
    }

    @PostConstruct
    public void init() {
        System.out.println("post construct, Request User hash : "+ this.hashCode());
    }
}
