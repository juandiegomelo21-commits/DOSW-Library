package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.model.User;
import edu.eci.dosw.library.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User("U001", "Juan");
    }

    @Test
    void testGetAllUsers_success() {
        when(userService.getAllUsers()).thenReturn(List.of(user));
        ResponseEntity<List<User>> response = userController.getAllUsers();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        assertEquals("U001", response.getBody().get(0).getId());
    }

    @Test
    void testGetUserById_success() {
        when(userService.getUserById("U001")).thenReturn(user);
        ResponseEntity<User> response = userController.getUserById("U001");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Juan", response.getBody().getName());
    }

    @Test
    void testGetUserById_notFound() {
        when(userService.getUserById("UNKNOWN"))
                .thenThrow(new NoSuchElementException("No encontrado"));
        assertThrows(NoSuchElementException.class,
                () -> userController.getUserById("UNKNOWN"));
    }

    @Test
    void testRegisterUser_success() {
        when(userService.registerUser(any(User.class))).thenReturn(user);
        ResponseEntity<User> response = userController.registerUser(user);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("U001", response.getBody().getId());
    }

    @Test
    void testRegisterUser_duplicate() {
        when(userService.registerUser(any(User.class)))
                .thenThrow(new IllegalArgumentException("Ya existe"));
        assertThrows(IllegalArgumentException.class,
                () -> userController.registerUser(user));
    }
}