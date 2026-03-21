package edu.eci.dosw.library.service;

import edu.eci.dosw.library.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
    }

    @Test
    void testRegisterUser_success() {
        User user = new User("U001", "Juan");
        User result = userService.registerUser(user);
        assertNotNull(result);
        assertEquals("U001", result.getId());
    }

    @Test
    void testRegisterUser_duplicateId_throwsException() {
        userService.registerUser(new User("U001", "Juan"));
        assertThrows(IllegalArgumentException.class,
                () -> userService.registerUser(new User("U001", "Pedro")));
    }

    @Test
    void testRegisterUser_nullUser_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> userService.registerUser(null));
    }

    @Test
    void testRegisterUser_emptyId_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.registerUser(new User("", "Juan")));
    }

    @Test
    void testRegisterUser_emptyName_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.registerUser(new User("U001", "")));
    }

    @Test
    void testGetAllUsers_returnsList() {
        userService.registerUser(new User("U001", "Juan"));
        userService.registerUser(new User("U002", "Maria"));
        List<User> users = userService.getAllUsers();
        assertEquals(2, users.size());
    }

    @Test
    void testGetUserById_success() {
        userService.registerUser(new User("U001", "Juan"));
        User result = userService.getUserById("U001");
        assertEquals("Juan", result.getName());
    }

    @Test
    void testGetUserById_notFound_throwsException() {
        assertThrows(NoSuchElementException.class, () -> userService.getUserById("UNKNOWN"));
    }

    @Test
    void testGetUserById_emptyId_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> userService.getUserById(""));
    }
}
