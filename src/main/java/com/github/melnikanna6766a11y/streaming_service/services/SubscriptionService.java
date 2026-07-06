package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.entity.SubscriptionPlan;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.SubscriptionPlansRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class SubscriptionService {
    private final SubscriptionPlansRepository subscriptionPlansRepository;
    private final ProfileRepository profileRepository;

    public SubscriptionService(SubscriptionPlansRepository subscriptionPlansRepository, ProfileRepository profileRepository) {
        this.subscriptionPlansRepository = subscriptionPlansRepository;
        this.profileRepository = profileRepository;
    }

    public List<SubscriptionPlan> getSubscriptionPlans() {
        return subscriptionPlansRepository.findAll();
    }

    @Transactional
    public void saveSubscription(long subscriptionId, String userName) {
        Profile profile = profileRepository.findByUserName(userName);
        profile.setSubscription(subscriptionPlansRepository.findById(subscriptionId).orElseThrow());
        profile.setSubscriptionEndDate(LocalDate.now().plusMonths(1));
        profileRepository.save(profile);
    }
}
