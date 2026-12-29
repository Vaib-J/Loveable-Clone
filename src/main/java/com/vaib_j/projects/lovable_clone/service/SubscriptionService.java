package com.vaib_j.projects.lovable_clone.service;

import com.vaib_j.projects.lovable_clone.dto.subscription.CheckoutRequest;
import com.vaib_j.projects.lovable_clone.dto.subscription.CheckoutResponse;
import com.vaib_j.projects.lovable_clone.dto.subscription.PortalResponse;
import com.vaib_j.projects.lovable_clone.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
