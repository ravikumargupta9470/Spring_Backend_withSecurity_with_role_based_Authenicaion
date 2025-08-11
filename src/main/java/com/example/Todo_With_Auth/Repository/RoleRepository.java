package com.example.Todo_With_Auth.Repository;

import com.example.Todo_With_Auth.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {

Optional<Role> findByName(String name);


}
