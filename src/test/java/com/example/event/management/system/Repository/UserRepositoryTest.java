package com.example.event.management.system.Repository;

import com.example.event.management.system.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveUser() {
        User user = new User();
        user.setUsername("karthika");
        user.setPassword("password123");

        User savedUser = userRepository.save(user);

        assertThat(savedUser).isNotNull();
        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getUsername()).isEqualTo("karthika");
    }

    @Test
    void testFindByUsername() {
        User user = new User();
        user.setUsername("admin");
        user.setPassword("adminpass");

        userRepository.save(user);

        User foundUser = userRepository.findByUsername("admin");
        assertThat(foundUser).isNotNull();
        assertThat(foundUser.getUsername()).isEqualTo("admin");
    }

    @Test
    void testFindByUsernameNotFound() {
        User foundUser = userRepository.findByUsername("nonexistent");
        assertThat(foundUser).isNull();
    }

    @Test
    void testDeleteUser() {
        User user = new User();
        user.setUsername("deleteuser");
        user.setPassword("pass");

        User savedUser = userRepository.save(user);
        userRepository.deleteById(savedUser.getId());

        User deletedUser = userRepository.findByUsername("deleteuser");
        assertThat(deletedUser).isNull();
    }
}
