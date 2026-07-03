package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.FollowingResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.SubscriptionPlanResponse;
import com.github.melnikanna6766a11y.streaming_service.mappers.ProfileMapper;
import com.github.melnikanna6766a11y.streaming_service.mappers.SubscriptionMapper;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import com.github.melnikanna6766a11y.streaming_service.services.SubscriptionService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/streaming_service/user")
public class ProfileController {

    private final ProfileService profileService;
    private final ProfileMapper profileMapper;
    private final SubscriptionService subscriptionService;
    private final SubscriptionMapper subscriptionMapper;

    public ProfileController(
            ProfileService profileService,
            ProfileMapper profileMapper,
            SubscriptionService subscriptionService,
            SubscriptionMapper subscriptionMapper
    ) {
        this.profileService = profileService;
        this.profileMapper = profileMapper;
        this.subscriptionService = subscriptionService;
        this.subscriptionMapper = subscriptionMapper;
    }

    @GetMapping("/{id}")
    public ProfileResponse getProfile(@PathVariable long id) {
        return profileMapper.toProfileResponse(profileService.getProfileById(id));
    }

    @GetMapping("/{id}/following")
    public Set<FollowingResponse> viewFollowing(@PathVariable long id) {
        return profileMapper.toFollowingResponseSet(profileService.getFollowings(id));
    }


    @GetMapping("/premium")
    public List<SubscriptionPlanResponse> getPremiumPlans() {
        return subscriptionMapper.toSubscriptionPlanResponse(subscriptionService.getSubscriptionPlans());
    }

    @PostMapping("/premium/{id}")
    public void payPremium(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        subscriptionService.saveSubscription(id, userDetails.getUsername());
    }

    @DeleteMapping("/{id}")
    public void deleteProfile(@PathVariable long id) {
        profileService.deleteProfile(id);
    }
}
