package com.netflix.servlet;

import java.util.ArrayList;
import java.util.List;

public class UserDatabase {
    // simple in-memory list to store users
    private static List<User> users = new ArrayList<>();

    public static void addUser(User user) {
        users.add(user);
    }

    public static User getUserByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }
}
