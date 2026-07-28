package com.example;

import java.util.*;

public class UserController {
    private final Map<Integer,User> users=new HashMap<>();

    public void add(User user){ users.put(user.getId(),user); }

    public void remove(int id){ users.remove(id); }

    public User findById(int id){ return users.get(id); }

    public User findByEmail(String email){
        return users.values().stream()
            .filter(u->u.getEmail().equals(email))
            .findFirst().orElse(null);
    }
}
