
package com.telecom.portal.controller;

import com.telecom.portal.model.Customer;
import com.telecom.portal.service.CustomerService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final String billingCurrency;

    public CustomerController(
            CustomerService customerService,
            @Value("${telecom.billing.currency}") String billingCurrency) {

        this.customerService = customerService;
        this.billingCurrency = billingCurrency;
    }

    // Get customer profile
    @GetMapping("/{customerId}")
    public Customer getCustomer(@PathVariable String customerId) {
        return customerService.getCustomer(customerId);
    }

    // Get data usage details
    @GetMapping("/{customerId}/usage")
    public Map<String, Object> getDataUsage(
            @PathVariable String customerId) {

        Customer customer = customerService.getCustomer(customerId);

        return Map.of(
                "totalDataGB", customer.getDataLimit(),
                "usedDataGB", customer.getDataUsed(),
                "remainingDataGB",
                customerService.getRemainingData(customerId),
                "usagePercentage",
                customerService.getDataUsagePercentage(customerId)
        );
    }

    // Get billing status
    @GetMapping("/{customerId}/billing")
    public Map<String, Object> getBilling(
            @PathVariable String customerId) {

        Customer customer = customerService.getCustomer(customerId);

        return Map.of(
                "monthlyBill", customer.getMonthlyBill(),
                "currency", billingCurrency,
                "paymentStatus",
                customerService.getBillingStatus(customerId)
        );
    }

    // Check plan eligibility
    @GetMapping("/plans/eligibility")
    public Map<String, Object> checkPlanEligibility(
            @RequestParam String planType) {

        boolean eligible =
                customerService.isEligibleForPlan(planType);

        return Map.of(
                "planType", planType,
                "eligible", eligible
        );
    }
}
