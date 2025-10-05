package com.example.scope.prototype.entity;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Student {

    @Autowired
    UserEntity2 user;

    Student() {
      System.out.println("Student has been created");
    }

    @PostConstruct
    public void init() {
        System.out.println("Post Construct in Student, Student hash: "+this.hashCode() +" User has: "+user.hashCode());
    }
}
