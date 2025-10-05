package com.example.scope.session.entity;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("singleton")
@Component
public class SessionUserEntity {

    SessionUserEntity() {
        System.out.println("SessionUserEntity has been initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("post construct, SessionUserEntity hash : "+ this.hashCode());
    }
}
