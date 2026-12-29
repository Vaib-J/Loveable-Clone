package com.vaib_j.projects.lovable_clone.service;

import com.vaib_j.projects.lovable_clone.dto.subscription.PlanLimitsResponse;
import com.vaib_j.projects.lovable_clone.dto.subscription.UsageTodayResponse;

public interface UsageService {
    public UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
