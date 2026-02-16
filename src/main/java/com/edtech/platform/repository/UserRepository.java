package com.edtech.platform.repository;

import com.edtech.platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    
    List<User> findByRole(User.UserRole role);
    
    Optional<User> findByEmailAndRole(String email, User.UserRole role);
    
    boolean existsByEmail(String email);
}
