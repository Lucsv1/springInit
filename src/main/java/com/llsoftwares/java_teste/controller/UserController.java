package com.llsoftwares.java_teste.controller;

import com.llsoftwares.java_teste.domain.User;
import com.llsoftwares.java_teste.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/home")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String helloWword(@RequestBody User body) {
        return userService.helloWord(body.getName());
    }

    @PostMapping("/{id}")
    public String helloWorld(@RequestParam(value = "filter", defaultValue = "nenhum") String filter, @PathVariable("id") String id, @RequestBody User body) {
        return "Hello Word" + filter + id;
    }
}
