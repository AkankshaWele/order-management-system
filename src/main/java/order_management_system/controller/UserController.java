// package order_management_system.controller;

// import order_management_system.dto.CreateUserRequest;
// import order_management_system.dto.UserResponse;
// import order_management_system.service.UserService;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import jakarta.validation.Valid;

// import java.util.List;

// @RestController
// @RequestMapping("/users")
// public class UserController {

//     private final UserService userService;

//     public UserController(UserService userService) {
//         this.userService = userService;
//     }

//     @PostMapping
//     public ResponseEntity<UserResponse> createUser(
//            // @RequestBody CreateUserRequest request) {
//            @Valid @RequestBody CreateUserRequest request ){

//         UserResponse createdUser = userService.createUser(request);

//         return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
//     }

//     @GetMapping
//     public ResponseEntity<List<UserResponse>> getAllUsers() {

//         return ResponseEntity.ok(userService.getAllUsers());
//     }

//     @GetMapping("/email/{email}")
//     public ResponseEntity<UserResponse> getUserByEmail(
//             @PathVariable String email) {

//         UserResponse user = userService.getUserByEmail(email);

//         if (user == null) {
//             return ResponseEntity.notFound().build();
//         }

//         return ResponseEntity.ok(user);
//     }
// }
package order_management_system.controller;

import jakarta.validation.Valid;
import order_management_system.dto.CreateUserRequest;
import order_management_system.dto.UserResponse;
import order_management_system.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request) {

        UserResponse createdUser = userService.createUser(request);

        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponse> getUserByEmail(
            @PathVariable String email) {

        UserResponse user = userService.getUserByEmail(email);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user);
    }
}