package com.e_com.e_com.app.repositories;

import com.e_com.e_com.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
