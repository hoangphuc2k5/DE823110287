package bai7.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bai7.entity.*;

public interface UserService {
    List<User> findAll();
    Optional<User> findById(String username);
    User save(User user);
    void deleteById(String username);
    List<User> findByUsernameContaining(String username);
    List<User> findByFullnameContaining(String fullname);
    List<User> findByEmailContaining(String email);
    Page<User> findAll(Pageable pageable);
    Page<User> findByUsernameContaining(String username, Pageable pageable);
    Page<User> findByFullnameContaining(String fullname, Pageable pageable);
    Page<User> findByEmailContaining(String email, Pageable pageable);
    User findByUsername(String username);
    User findByEmail(String email);
}