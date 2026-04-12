package edu.eci.dosw.library.core.service;

import edu.eci.dosw.library.core.exception.UserNotFoundException;
import edu.eci.dosw.library.core.model.User;
import edu.eci.dosw.library.core.util.IdGeneratorUtil;
import edu.eci.dosw.library.core.util.ValidationUtil;
import edu.eci.dosw.library.persistence.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User registerUser(String name) {
        ValidationUtil.validateNotEmpty(name, "Nombre del usuario");
        User user = new User();
        user.setId(IdGeneratorUtil.generateUserId());
        user.setName(name);
        log.info("Usuario registrado: {}", name);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(String userId) {
        ValidationUtil.validateNotEmpty(userId, "ID del usuario");
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }
}
