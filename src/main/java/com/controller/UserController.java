package com.controller;

import com.dto.UserDTO;
import com.entity.User;
import com.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class UserController {

    @Autowired
    UserService service;

    @PostMapping("/register")
    public String register(@RequestBody User u) {
        return service.register(u);
    }

    //login server post
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDTO userdto) {

        if(userdto.getUsername().equals("admin") && userdto.getPassword().equals("admin#543")){
//            role is admin
//            login is successful
            User adminuser = new User();
            adminuser.setRole("admin");
            adminuser.setFirstname("Admin");
            return ResponseEntity.ok(adminuser);
        }

        else{
            User existinguser = service.login(userdto);
            if (existinguser != null) {
                return ResponseEntity.ok(existinguser);
            } else {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body("username or password is invalid");
            }
        }
    }


//    @DeleteMapping("/deleteuser")
//    public String deleteUser(@RequestParam int userid) {
//        return service.deleteUser(userid);
//    }
}
