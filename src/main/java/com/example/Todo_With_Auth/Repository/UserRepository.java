package com.example.Todo_With_Auth.Repository;

import com.example.Todo_With_Auth.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    //custom query
    Optional<User> findByUsername(String username);
//    Boolean exitsByEmail(String email);
    Optional<User> findByUsernameOrEmail(String username, String email);
    Optional<User>findByEmail(String email);



}
