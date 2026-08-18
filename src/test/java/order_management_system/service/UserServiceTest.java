package order_management_system.service;

import order_management_system.dto.CreateUserRequest;
import order_management_system.dto.UserResponse;
import order_management_system.entity.User;
import order_management_system.exception.DuplicateEmailException;
import order_management_system.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private CreateUserRequest createUserRequest;

    @BeforeEach
    void setUp() {
        createUserRequest = new CreateUserRequest();
        createUserRequest.setUsername("newuser");
        createUserRequest.setEmail("newuser@example.com");
        createUserRequest.setPassword("password123");
    }

    @Test
    void createUser_shouldCreateUserSuccessfully() {

        User savedUser = new User(
                "newuser",
                "newuser@example.com",
                "password123"
        );

        savedUser.setId(3L);

        when(userRepository.existsByEmail("newuser@example.com"))
                .thenReturn(false);

        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        UserResponse response = userService.createUser(createUserRequest);

        assertNotNull(response);
        assertEquals(3L, response.getId());
        assertEquals("newuser", response.getUsername());
        assertEquals("newuser@example.com", response.getEmail());

        verify(userRepository).existsByEmail("newuser@example.com");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void createUser_shouldThrowExceptionWhenEmailAlreadyExists() {

        when(userRepository.existsByEmail("newuser@example.com"))
                .thenReturn(true);

        assertThrows(
                DuplicateEmailException.class,
                () -> userService.createUser(createUserRequest)
        );

        verify(userRepository)
                .existsByEmail("newuser@example.com");

        verify(userRepository, never())
                .save(any(User.class));
    }

    @Test
    void getAllUsers_shouldReturnUsers() {

        User user1 = new User(
                "akanksha",
                "akanksha@example.com",
                "password"
        );
        user1.setId(1L);

        User user2 = new User(
                "testuser",
                "testuser@example.com",
                "password"
        );
        user2.setId(2L);

        when(userRepository.findAll())
                .thenReturn(List.of(user1, user2));

        List<UserResponse> response = userService.getAllUsers();

        assertNotNull(response);
        assertEquals(2, response.size());

        assertEquals(1L, response.get(0).getId());
        assertEquals("akanksha", response.get(0).getUsername());

        assertEquals(2L, response.get(1).getId());
        assertEquals("testuser", response.get(1).getUsername());

        verify(userRepository).findAll();
    }

    @Test
    void getUserByEmail_shouldReturnUserWhenFound() {

        User user = new User(
                "akanksha",
                "akanksha@example.com",
                "password"
        );
        user.setId(1L);

        when(userRepository.findByEmail("akanksha@example.com"))
                .thenReturn(Optional.of(user));

        UserResponse response =
                userService.getUserByEmail("akanksha@example.com");

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("akanksha", response.getUsername());
        assertEquals("akanksha@example.com", response.getEmail());

        verify(userRepository)
                .findByEmail("akanksha@example.com");
    }

    @Test
    void getUserByEmail_shouldReturnNullWhenUserNotFound() {

        when(userRepository.findByEmail("notfound@example.com"))
                .thenReturn(Optional.empty());

        UserResponse response =
                userService.getUserByEmail("notfound@example.com");

        assertNull(response);

        verify(userRepository)
                .findByEmail("notfound@example.com");
    }
}