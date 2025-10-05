package com.example.scope.prototype.entity;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("prototype")
@Component
public class UserEntity2 {

    UserEntity2() {
        System.out.println("User has been initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("post construct, User hash : "+ this.hashCode());
    }
}
