package edu.eci.dosw.library.service;

import edu.eci.dosw.library.core.exception.UserNotFoundException;
import edu.eci.dosw.library.core.model.User;
import edu.eci.dosw.library.core.service.UserService;
import edu.eci.dosw.library.persistence.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias - UserService")
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    @DisplayName("registerUser: registra usuario exitosamente")
    void registerUser_success() {
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));

        User user = userService.registerUser("Juan Perez");

        assertNotNull(user);
        assertTrue(user.getId().startsWith("USR_"));
        assertEquals("Juan Perez", user.getName());
        verify(userRepository).save(any(User.class));
    }

    @Test
    @DisplayName("registerUser: lanza excepcion si nombre vacio")
    void registerUser_emptyName_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.registerUser(""));
    }

    @Test
    @DisplayName("registerUser: lanza excepcion si nombre es nulo")
    void registerUser_nullName_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.registerUser(null));
    }

    @Test
    @DisplayName("getAllUsers: retorna lista vacia si no hay usuarios")
    void getAllUsers_empty() {
        when(userRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(userService.getAllUsers().isEmpty());
    }

    @Test
    @DisplayName("getAllUsers: retorna todos los usuarios")
    void getAllUsers_returnsAll() {
        User u1 = new User(); u1.setId("USR_1"); u1.setName("Ana");
        User u2 = new User(); u2.setId("USR_2"); u2.setName("Luis");
        when(userRepository.findAll()).thenReturn(List.of(u1, u2));

        assertEquals(2, userService.getAllUsers().size());
    }

    @Test
    @DisplayName("getUserById: retorna el usuario correcto")
    void getUserById_found() {
        User user = new User(); user.setId("USR_1"); user.setName("Ana");
        when(userRepository.findById("USR_1")).thenReturn(Optional.of(user));

        assertEquals("Ana", userService.getUserById("USR_1").getName());
    }

    @Test
    @DisplayName("getUserById: lanza UserNotFoundException si no existe")
    void getUserById_notFound_throws() {
        when(userRepository.findById("USR_x")).thenReturn(Optional.empty());
        assertThrows(UserNotFoundException.class,
                () -> userService.getUserById("USR_x"));
    }

    @Test
    @DisplayName("getUserById: lanza excepcion si ID vacio")
    void getUserById_emptyId_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.getUserById(""));
    }
}
