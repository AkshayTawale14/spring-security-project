package com.techakshay.security.repository;

import com.techakshay.security.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository("userRepository")
public interface UserRepository extends JpaRepository<User, Integer> {

    // inbuilt methods for data
    User findByUsername(String username);

}
