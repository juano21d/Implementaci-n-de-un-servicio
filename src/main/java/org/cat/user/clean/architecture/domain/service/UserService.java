package org.cat.user.clean.architecture.domain.service;

import org.cat.user.clean.architecture.domain.model.User;

import java.util.List;

public class UserService {

    public static List<User> filterByLastName (List<User> users, String lastname){
        return users.stream()
                .filter(user -> user.getLastName().equalsIgnoreCase(lastname))
                .toList();
    }
}
