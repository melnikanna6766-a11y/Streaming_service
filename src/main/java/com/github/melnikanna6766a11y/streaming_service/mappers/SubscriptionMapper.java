package com.github.melnikanna6766a11y.streaming_service.mappers;

import com.github.melnikanna6766a11y.streaming_service.dto.SubscriptionPlanResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.SubscriptionPlan;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface SubscriptionMapper {
    public List<SubscriptionPlanResponse> toSubscriptionPlanResponse(List<SubscriptionPlan> plans);

}
