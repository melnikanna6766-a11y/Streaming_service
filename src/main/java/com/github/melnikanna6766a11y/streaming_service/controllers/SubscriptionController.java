package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.SubscriptionPlanResponse;
import com.github.melnikanna6766a11y.streaming_service.mappers.SubscriptionMapper;
import com.github.melnikanna6766a11y.streaming_service.services.SubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/streaming_service/subscription")
public class SubscriptionController {
    private final SubscriptionService subscriptionService;
    private final SubscriptionMapper subscriptionMapper;

    public SubscriptionController(SubscriptionService subscriptionService, SubscriptionMapper subscriptionMapper) {
        this.subscriptionService = subscriptionService;
        this.subscriptionMapper = subscriptionMapper;
    }

    @GetMapping("")
    public List<SubscriptionPlanResponse> getSubscriptionPlans() {
        return subscriptionMapper.toSubscriptionPlanResponse(subscriptionService.getSubscriptionPlans());
    }

    @PostMapping("/{id}")
    public ResponseEntity<String> paySubscription(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        subscriptionService.saveSubscription(id, userDetails.getUsername());
        return ResponseEntity.ok("ok");
    }
}
