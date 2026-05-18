package com.example.SpringTestWithList.controller;

import com.example.SpringTestWithList.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class controller {

//    List<String> users = new ArrayList<>();
//
//
//
//    @PostMapping("/users")
//    public String createUsers(@RequestParam String name){
//    users.add(name);
//    return "User added successfully";
//    }
//
//
//    @GetMapping("/users")
//    public List<String> allUsers (){
//        return users;
//    }
//
//    @PutMapping("/update/{id}")
//    public String updateUsers(@PathVariable int id ,@RequestParam String newName){
//        if (id <= users.size()){
//            users.set(id,newName);
//            return "User Updated successfully";
//        }
//        return "New name is :"+newName;
//    }
//
//
//    @DeleteMapping("/users/{id}")
//    public String deleteUsers(@PathVariable int id){
//        if (id < users.size()){
//            users.remove(id);
//        }
//        return "User deleted successfully";
//    }


    List<User> userList = new ArrayList<>();

    @PostMapping("/users")
    public String createUsers(@RequestBody User temp){
        userList.add(temp);
    return "This User added";
    }

    @GetMapping("/users")
    public List<User> allUsers (){
        return userList;
    }


    @PutMapping("/users")
    public String Update(@RequestParam int index , @RequestBody User newUser){
        if (index<= userList.size()){
            userList.set(index,newUser);
        }
        return "User Updated.";
    }


    @DeleteMapping("/users")
    public String deleteUser(@RequestParam int index){
        if (index<= userList.size()){
            userList.remove(index);
        }else {
            return "Invalid Index";
        }
        return "User removed.";
    }

}
