package com.gravity.user.service;

import com.gravity.user.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        users.add(new User("Anshuman", 22, "anshuman@example.com"));
        users.add(new User("Akshaya", 25, "akshaya@example.com"));
        users.add(new User("Rahul", 23, "rahul@example.com"));
        return users;
    }
}
