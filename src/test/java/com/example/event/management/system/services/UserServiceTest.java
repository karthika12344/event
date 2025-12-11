package com.example.event.management.system.services;

import com.example.event.management.system.Repository.UserRepository;
import com.example.event.management.system.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // -------------------------------
    // TEST 1 : Register User
    // -------------------------------
    @Test
    void testRegisterUser() {

        User user = new User();
        user.setEmail("test@gmail.com");
        user.setPassword("12345");

        when(userRepository.save(user)).thenReturn(user);

        User savedUser = userService.register(user);

        assertNotNull(savedUser);
        assertEquals("test@gmail.com", savedUser.getEmail());
        verify(userRepository, times(1)).save(user);
    }

    // -------------------------------
    // TEST 2 : Login Success
    // -------------------------------
    @Test
    void testLoginSuccess() {

        User user = new User();
        user.setEmail("test@gmail.com");
        user.setPassword("12345");

        when(userRepository.findByEmail("test@gmail.com")).thenReturn(user);

        User loggedInUser = userService.login("test@gmail.com", "12345");

        assertNotNull(loggedInUser);
        assertEquals("test@gmail.com", loggedInUser.getEmail());
    }

    // -------------------------------
    // TEST 3 : Login Failed (Wrong Password)
    // -------------------------------
    @Test
    void testLoginFailedWrongPassword() {

        User user = new User();
        user.setEmail("test@gmail.com");
        user.setPassword("12345");

        when(userRepository.findByEmail("test@gmail.com")).thenReturn(user);

        User loggedInUser = userService.login("test@gmail.com", "wrongpass");

        assertNull(loggedInUser);
    }

    // -------------------------------
    // TEST 4 : Login Failed (User Not Found)
    // -------------------------------
    @Test
    void testLoginUserNotFound() {

        when(userRepository.findByEmail("unknown@gmail.com")).thenReturn(null);

        User loggedInUser = userService.login("unknown@gmail.com", "12345");

        assertNull(loggedInUser);
    }
}
