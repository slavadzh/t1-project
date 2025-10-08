package org.example.clientprocessing.repository;

import org.example.clientprocessing.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
