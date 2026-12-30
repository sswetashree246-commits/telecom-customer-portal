
package com.telecom.portal.controller;

import com.telecom.portal.model.Customer;
import com.telecom.portal.service.CustomerService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final CustomerService customerService;
    private final String defaultCustomerId;
    private final String billingCurrency;
    private final String appEnvironment;

    public DashboardController(
            CustomerService customerService,
            @Value("${telecom.customer.default-id}") String defaultCustomerId,
            @Value("${telecom.billing.currency}") String billingCurrency,
            @Value("${app.environment}") String appEnvironment) {

        this.customerService = customerService;
        this.defaultCustomerId = defaultCustomerId;
        this.billingCurrency = billingCurrency;
        this.appEnvironment = appEnvironment;
    }

    @GetMapping("/")
    public String showDashboard(Model model) {

        Customer customer =
                customerService.getCustomer(defaultCustomerId);

        model.addAttribute("customer", customer);

        model.addAttribute(
                "remainingData",
                customerService.getRemainingData(defaultCustomerId)
        );

        model.addAttribute(
                "usagePercentage",
                customerService.getDataUsagePercentage(defaultCustomerId)
        );

        model.addAttribute("billingCurrency", billingCurrency);
        model.addAttribute("appEnvironment", appEnvironment);

        return "index";
    }
}
