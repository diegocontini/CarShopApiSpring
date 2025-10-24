package com.contini.dev.CarshopApiSpring.repositories;

import com.contini.dev.CarshopApiSpring.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
