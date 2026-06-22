package com.example.table;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins="http://localhost:3006")
public class LoginController {
    @PostMapping("/login")
    public String login(@RequestBody UserLogin login){
        if("abi".equals(login.getUsername())&&"hello".equals(login.getPassword())){
            return "From back end:Login Successful";
        }
        else{
            return "Login failed";
        }
    }
    //Inner class for request body
    static class UserLogin{
        private String username;
        private String password;

        //getters and setters
        public String getUsername(){return username;}
        public void setUsername(String username){this.username=username;}
        public String getPassword(){return password;}
        public void setPassword(String password){this.password=password;}
    }
}