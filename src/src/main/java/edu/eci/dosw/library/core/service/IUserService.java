package edu.eci.dosw.library.core.service;

import edu.eci.dosw.library.core.model.User;

import java.util.List;

public interface IUserService {
    User registerUser(String name);
    List<User> getAllUsers();
    User getUserById(String userId);
}
