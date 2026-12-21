package com.smurfchad.subscription_service.db.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smurfchad.subscription_service.db.entity.SubscriptionType;
import com.smurfchad.subscription_service.db.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    List<User> findAllBySubscriptionTypeAndEndTimeBefore(SubscriptionType subscriptionType, LocalDateTime now);

}
