package com.smurfchad.subscription_service.dto;

import java.time.LocalDateTime;

import com.smurfchad.subscription_service.db.entity.SubscriptionType;

public record UserDto(
    String email,
    SubscriptionType subscriptionType,
    LocalDateTime endTime
) {

}
