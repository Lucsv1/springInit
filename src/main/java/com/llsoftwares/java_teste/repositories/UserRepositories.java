package com.llsoftwares.java_teste.repositories;

import com.llsoftwares.java_teste.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepositories extends JpaRepository<User, Long> {
    UserDetails findByUsername(String username);
}
