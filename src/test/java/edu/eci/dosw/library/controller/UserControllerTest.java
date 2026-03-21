package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.dto.UserRequestDTO;
import edu.eci.dosw.library.dto.UserResponseDTO;
import edu.eci.dosw.library.mapper.UserMapper;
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

    @Mock private UserService userService;
    @Mock private UserMapper userMapper;
    @InjectMocks private UserController userController;

    private User user;
    private UserResponseDTO responseDTO;
    private UserRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User("U001", "Juan");

        responseDTO = new UserResponseDTO();
        responseDTO.setId("U001");
        responseDTO.setName("Juan");

        requestDTO = new UserRequestDTO();
        requestDTO.setId("U001");
        requestDTO.setName("Juan");
    }

    @Test
    void testGetAllUsers_success() {
        when(userService.getAllUsers()).thenReturn(List.of(user));
        when(userMapper.toDTO(any())).thenReturn(responseDTO);
        ResponseEntity<List<UserResponseDTO>> response = userController.getAllUsers();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void testGetUserById_success() {
        when(userService.getUserById("U001")).thenReturn(user);
        when(userMapper.toDTO(any())).thenReturn(responseDTO);
        ResponseEntity<UserResponseDTO> response = userController.getUserById("U001");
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
        when(userMapper.toModel(any())).thenReturn(user);
        when(userService.registerUser(any())).thenReturn(user);
        when(userMapper.toDTO(any())).thenReturn(responseDTO);
        ResponseEntity<UserResponseDTO> response = userController.registerUser(requestDTO);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("U001", response.getBody().getId());
    }

    @Test
    void testRegisterUser_duplicate() {
        when(userMapper.toModel(any())).thenReturn(user);
        when(userService.registerUser(any()))
                .thenThrow(new IllegalArgumentException("Ya existe"));
        assertThrows(IllegalArgumentException.class,
                () -> userController.registerUser(requestDTO));
    }
}