package com.example.event.management.system.Controllers;

import com.example.event.management.system.model.User;
import com.example.event.management.system.services.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AuthControllerTest {

    @Mock
    private AuthService authService;

    @Mock
    private Model model;

    @InjectMocks
    private AuthController authController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // -------------------------------
    // 1. GET /login
    // -------------------------------
    @Test
    void testLoginForm() {
        String view = authController.loginForm(model);

        verify(model).addAttribute(eq("user"), any(User.class));
        assertEquals("login", view);
    }

    // -------------------------------
    // 2. POST /login  (Success)
    // -------------------------------
    @Test
    void testLoginSuccess() {
        User requestUser = new User();
        requestUser.setUsername("john");
        requestUser.setPassword("1234");

        User fakeUser = new User();
        fakeUser.setUsername("john");

        when(authService.login("john", "1234")).thenReturn(fakeUser);

        String view = authController.login(requestUser, model);

        assertEquals("redirect:/", view);
    }

    // -------------------------------
    // 3. POST /login (Invalid credentials)
    // -------------------------------
    @Test
    void testLoginFailure() {
        User requestUser = new User();
        requestUser.setUsername("wrong");
        requestUser.setPassword("pass");

        when(authService.login("wrong", "pass")).thenReturn(null);

        String view = authController.login(requestUser, model);

        verify(model).addAttribute("error", "Invalid Credentials");
        assertEquals("login", view);
    }

    // -------------------------------
    // 4. GET /register
    // -------------------------------
    @Test
    void testRegisterForm() {
        String view = authController.registerForm(model);

        verify(model).addAttribute(eq("user"), any(User.class));
        assertEquals("register", view);
    }

    // -------------------------------
    // 5. POST /register
    // -------------------------------
    @Test
    void testRegisterSuccess() {
        User newUser = new User();
        newUser.setUsername("newUser");

        String view = authController.register(newUser, model);

        verify(authService).register(newUser);
        verify(model).addAttribute("success", "Registration Successful");

        assertEquals("login", view);
    }
}
