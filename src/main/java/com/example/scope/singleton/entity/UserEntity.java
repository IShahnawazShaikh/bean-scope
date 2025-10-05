package com.example.scope.singleton.entity;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("singleton")
@Component
public class UserEntity {

    UserEntity() {
        System.out.println("Singleton User has been initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("post construct, Singleton User hash : "+ this.hashCode());
    }
}
