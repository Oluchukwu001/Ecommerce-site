package oluGod.Ecommerce.app.controller;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.Request.UserRequest;
import oluGod.Ecommerce.app.Response.ApiResponse;
import oluGod.Ecommerce.app.exceptions.InvalidException;
import oluGod.Ecommerce.app.exceptions.NotFoundException;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.User;
import oluGod.Ecommerce.app.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("${api.prefix}/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @PostMapping("/user/create")
    public ResponseEntity<ApiResponse> createUser(@RequestBody UserRequest request){
        try {
            User user=userService.createUser(request);
            return ResponseEntity.ok(new ApiResponse("User created",null));
        } catch (InvalidException e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(),INTERNAL_SERVER_ERROR));
        }
    }

    @PutMapping("/user/{userId}/edit")
    public ResponseEntity<ApiResponse> editUser(@PathVariable Long userId,@RequestBody UserRequest request){
        try {
            User user=userService.editUser(userId,request);
            return ResponseEntity.ok(new ApiResponse("user's details updated!",null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(),BAD_REQUEST));
        }
    }

    @GetMapping("/user/{userId}/user")
    public ResponseEntity<ApiResponse> getUser(@PathVariable Long userId){
        try {
            User user=userService.findUserById(userId);
            return ResponseEntity.ok(new ApiResponse("user found",user));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        }
    }

    @GetMapping("/user/users")
    public ResponseEntity<ApiResponse> getAllUsers(){
        try {
            List<User> users=userService.getAllUsers();
            return ResponseEntity.ok(new ApiResponse("users found",users));
        } catch (NotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        }
    }

    @DeleteMapping("/user/{userId}/delete")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long userId){
        try {
            userService.deleteUser(userId);
            return ResponseEntity.ok(new ApiResponse("user deleted",null));
        } catch (NotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        }
    }
}
