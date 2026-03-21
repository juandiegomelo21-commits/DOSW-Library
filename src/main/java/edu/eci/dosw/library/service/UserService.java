package edu.eci.dosw.library.service;

import edu.eci.dosw.library.model.User;
import edu.eci.dosw.library.util.ValidationUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final List<User> users = new ArrayList<>();

    public User registerUser(User user) {
        ValidationUtil.validateNotNull(user, "User");
        ValidationUtil.validateNotEmpty(user.getId(), "User ID");
        ValidationUtil.validateNotEmpty(user.getName(), "User name");
        boolean exists = users.stream().anyMatch(u -> u.getId().equals(user.getId()));
        if (exists) throw new IllegalArgumentException("Ya existe un usuario con ID: " + user.getId());
        users.add(user);
        log.info("Usuario registrado: {}", user.getName());
        return user;
    }

    public List<User> getAllUsers() {
        return Collections.unmodifiableList(users);
    }

    public User getUserById(String id) {
        ValidationUtil.validateNotEmpty(id, "User ID");
        return users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado con ID: " + id));
    }
}
