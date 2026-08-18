// package order_management_system.service;

// import order_management_system.entity.User;
// import order_management_system.repository.UserRepository;
// import org.springframework.stereotype.Service;

// import java.util.List;
// import java.util.Optional;

// @Service
// public class UserService {

//     private final UserRepository userRepository;

//     public UserService(UserRepository userRepository) {
//         this.userRepository = userRepository;
//     }

//     public User createUser(User user) {
//         if (userRepository.existsByEmail(user.getEmail())) {
//             throw new RuntimeException("Email already exists");
//         }

//         return userRepository.save(user);
//     }

//     public List<User> getAllUsers() {
//         return userRepository.findAll();
//     }

//     public Optional<User> getUserByEmail(String email) {
//         return userRepository.findByEmail(email);
//     }
// }
package order_management_system.service;

import order_management_system.dto.CreateUserRequest;
import order_management_system.dto.UserResponse;
import order_management_system.entity.User;
import order_management_system.repository.UserRepository;
import org.springframework.stereotype.Service;
import order_management_system.exception.DuplicateEmailException;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse createUser(CreateUserRequest request) {

        // if (userRepository.existsByEmail(request.getEmail())) {
        //     throw new RuntimeException("Email already exists");
        // }
        if (userRepository.existsByEmail(request.getEmail())) {
    throw new DuplicateEmailException("Email already exists");
}

        User user = new User(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail()
        );
    }

    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail()
                ))
                .toList();
    }

    public UserResponse getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail()
                ))
                .orElse(null);
    }
}