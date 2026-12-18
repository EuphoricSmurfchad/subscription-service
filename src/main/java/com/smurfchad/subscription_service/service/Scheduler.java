package com.smurfchad.subscription_service.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class Scheduler {

    private final UserService service;

    @Scheduled(fixedDelay = 100000000)
    public void checkAllPaidSubscribers(){
        service.checkAllPaidSubscribers();
    }

}
