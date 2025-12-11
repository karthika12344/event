package com.example.event.management.system.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testUserSettersAndGetters() {

        User user = new User();

        user.setId(1L);
        user.setUsername("karthik");
        user.setPassword("12345");

        assertEquals(1L, user.getId());
        assertEquals("karthik", user.getUsername());
        assertEquals("12345", user.getPassword());
    }

    @Test
    void testUserObjectCreation() {

        User user = new User();

        assertNull(user.getId());
        assertNull(user.getUsername());
        assertNull(user.getPassword());
    }

    @Test
    void testLombokDataMethods() {

        User u1 = new User();
        u1.setId(10L);
        u1.setUsername("test");
        u1.setPassword("pass");

        User u2 = new User();
        u2.setId(10L);
        u2.setUsername("test");
        u2.setPassword("pass");

        // @Data generates equals() and hashCode()
        assertEquals(u1, u2);
        assertEquals(u1.hashCode(), u2.hashCode());
    }
@Test
void testUsernameUniqueColumnExists() {
    boolean hasUnique = false;

    try {
        hasUnique = User.class
                .getDeclaredField("username")
                .getAnnotation(jakarta.persistence.Column.class)   // FIXED HERE
                .unique();
    } catch (NoSuchFieldException e) {
        fail("username field is missing");
    }

    assertTrue(hasUnique, "username field must have unique=true");
}
}