package com.smurfchad.subscription_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smurfchad.subscription_service.db.entity.SubscriptionType;
import com.smurfchad.subscription_service.db.entity.User;
import com.smurfchad.subscription_service.db.repository.UserRepository;
import com.smurfchad.subscription_service.dto.UserDto;
import com.smurfchad.subscription_service.exception.UserNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    @Transactional
    public UserDto createUser(UserDto userDto) {
        User user = new User();
        user.setEmail(userDto.email());
        user.setEndTime(userDto.endTime());
        user.setSubscriptionType(userDto.subscriptionType());
        repository.save(user);
        return userDto;
    }

    @Transactional(readOnly = true)
    public UserDto getUser(String email) {
        User user = repository.findById(email)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return new UserDto(
                user.getEmail(),
                user.getSubscriptionType(),
                user.getEndTime());
    }

    @Transactional
    public void deleteUser(String email) {
        repository.findById(email)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        repository.deleteById(email);
    }

    @Transactional
    public UserDto updateUser(String email, UserDto userDto) {
        User user = repository.findById(email)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        user.setSubscriptionType(userDto.subscriptionType());
        user.setEndTime(userDto.endTime());
        repository.save(user);
        return userDto;
    }

    @Transactional
    public List<String> checkAllPaidSubscribers(){
        List<User> users = repository.findAllBySubscriptionTypeAndEndTimeBefore(
            SubscriptionType.PAID,
            LocalDateTime.now()
        );
        if (users.isEmpty()){
            return null;
        }
        users.forEach(x -> x.setSubscriptionType(SubscriptionType.FREE));
        repository.saveAll(users);
        return users.stream()
                .map(x -> x.getEmail())
                .toList();
    }
}
