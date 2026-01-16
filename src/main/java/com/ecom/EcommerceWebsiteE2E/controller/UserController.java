package com.ecom.EcommerceWebsiteE2E.controller;

import com.ecom.EcommerceWebsiteE2E.UserService;
import lombok.RequiredArgsConstructor;
import model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController("/ecomerce")
@RequiredArgsConstructor // this will create setters for the final declared user details
public class UserController {
    // Response entity wrap response in it with all customize Status code, Response
    private final UserService userService;

    @GetMapping("/v1/users")
    public ResponseEntity<List<User>> getAllUsers(){
        //User Authentication and Authorization
        // response should contains the JWT tokens
        return ResponseEntity.ok(userService.fetchAllUsers());
    }

    @PostMapping("/v1/createUser")
    public ResponseEntity<List<User>> crearteUser(@RequestBody User user){
        return ResponseEntity.status(HttpStatus.CREATED).body(
        userService.addUser(user));
    }

    @PostMapping("/v1/getUser/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id ){
        return userService.getUserById(id).
                map(ResponseEntity :: ok).
                orElseGet(()->ResponseEntity.notFound().build());
    }

    @PutMapping("/v1/updateUser")
    public ResponseEntity<User> updateUser(@RequestBody User user){
        if(Objects.isNull(user.getId())){
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Id cannot be Null");
        }

        return ResponseEntity.status(HttpStatus.OK).
                body(userService.updateExistingUser(user));
    }

    @DeleteMapping("/v1/deleteUser")
    public ResponseEntity<User> deleteUser(@RequestBody User user){

        return ResponseEntity.status(HttpStatus.OK).body(new User());
    }
}
