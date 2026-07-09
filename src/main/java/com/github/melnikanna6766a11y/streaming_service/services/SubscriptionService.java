package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.SubscriptionPlanResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.mappers.SubscriptionMapper;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.SubscriptionPlansRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class SubscriptionService {
    private final SubscriptionPlansRepository subscriptionPlansRepository;
    private final ProfileRepository profileRepository;
    private final SubscriptionMapper subscriptionMapper;

    public List<SubscriptionPlanResponse> getSubscriptionPlans() {
        return subscriptionMapper.toSubscriptionPlanResponse(subscriptionPlansRepository.findAll());
    }

    @Transactional
    public void saveSubscription(long subscriptionId, String userName) {
        Profile profile = profileRepository.findByUserName(userName);
        profile.setSubscription(subscriptionPlansRepository.findById(subscriptionId).orElseThrow(NoFoundIdException::new));
        profile.setSubscriptionEndDate(LocalDate.now().plusMonths(1));
        profileRepository.save(profile);
    }
}
