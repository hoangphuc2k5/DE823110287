package bai7.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import bai7.entity.*;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    
    List<User> findByUsernameContaining(String username);
    
    List<User> findByFullnameContaining(String fullname);
    
    List<User> findByEmailContaining(String email);
    
    Page<User> findByUsernameContaining(String username, Pageable pageable);
    
    Page<User> findByFullnameContaining(String fullname, Pageable pageable);
    
    Page<User> findByEmailContaining(String email, Pageable pageable);
    
    User findByUsername(String username);
    
    User findByEmail(String email);
}