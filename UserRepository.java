package com.technova.shopai.repository;

import com.technova.shopai.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Sử dụng @EntityGraph để ép JPA thực hiện duy nhất 1 câu query LEFT JOIN, giải quyết triệt để lỗi N+1
    @EntityGraph(attributePaths = {"roles"})
    Optional<User> findByUsername(String username);
}