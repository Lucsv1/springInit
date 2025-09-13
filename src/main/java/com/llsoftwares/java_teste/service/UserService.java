package com.llsoftwares.java_teste.service;

import com.llsoftwares.java_teste.exception.EventFullException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserService {


    public String helloWord(String name) {
        if (!name.equals("Lucas")) {
            throw new EventFullException("Nome nao e lucas!");
        }
        return "Hello Word" + name;
    }
}
