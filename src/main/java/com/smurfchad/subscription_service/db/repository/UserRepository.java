package com.smurfchad.subscription_service.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smurfchad.subscription_service.db.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

}
