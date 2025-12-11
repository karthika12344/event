package com.example.event.management.system.services;

import com.example.event.management.system.Repository.UserRepository;
import com.example.event.management.system.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegister() {
        User user = new User();
        user.setUsername("karthika");
        user.setPassword("12345");

        when(userRepository.save(user)).thenReturn(user);

        User registered = authService.register(user);
        assertThat(registered).isNotNull();
        assertThat(registered.getUsername()).isEqualTo("karthika");

        verify(userRepository, times(1)).save(user);
    }

    @Test
    void testLoginSuccess() {
        User user = new User();
        user.setUsername("karthika");
        user.setPassword("12345");

        when(userRepository.findByUsername("karthika")).thenReturn(user);

        User loggedIn = authService.login("karthika", "12345");
        assertThat(loggedIn).isNotNull();
        assertThat(loggedIn.getUsername()).isEqualTo("karthika");
    }

    @Test
    void testLoginFailureWrongPassword() {
        User user = new User();
        user.setUsername("karthika");
        user.setPassword("12345");

        when(userRepository.findByUsername("karthika")).thenReturn(user);

        User loggedIn = authService.login("karthika", "wrongpass");
        assertThat(loggedIn).isNull();
    }

    @Test
    void testLoginFailureUserNotFound() {
        when(userRepository.findByUsername("unknown")).thenReturn(null);

        User loggedIn = authService.login("unknown", "12345");
        assertThat(loggedIn).isNull();
    }
}
