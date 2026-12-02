package com.AirBnb.airbnbApp.repository;

import com.AirBnb.airbnbApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);



}
