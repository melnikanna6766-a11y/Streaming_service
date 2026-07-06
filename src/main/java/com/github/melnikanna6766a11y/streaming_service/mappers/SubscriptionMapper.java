package com.github.melnikanna6766a11y.streaming_service.mappers;

import com.github.melnikanna6766a11y.streaming_service.dto.SubscriptionPlanResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.SubscriptionPlan;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SubscriptionMapper {
    public List<SubscriptionPlanResponse> toSubscriptionPlanResponse(List<SubscriptionPlan> plans);

}
