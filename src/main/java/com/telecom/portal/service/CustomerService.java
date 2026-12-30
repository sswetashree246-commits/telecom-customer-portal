
package com.telecom.portal.service;

import com.telecom.portal.model.Customer;
import com.telecom.portal.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer getCustomer(String customerId) {

        return customerRepository.findByCustomerId(customerId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Customer not found: " + customerId));
    }

    public double getRemainingData(String customerId) {

        Customer customer = getCustomer(customerId);

        return Math.max(
                0,
                customer.getDataLimit() - customer.getDataUsed()
        );
    }

    public double getDataUsagePercentage(String customerId) {

        Customer customer = getCustomer(customerId);

        if (customer.getDataLimit() <= 0) {
            throw new IllegalStateException(
                    "Data allowance must be greater than zero");
        }

        return (customer.getDataUsed() /
                customer.getDataLimit()) * 100;
    }

    public String getBillingStatus(String customerId) {

        Customer customer = getCustomer(customerId);

        return customer.getPaymentStatus();
    }

    public boolean isEligibleForPlan(String planType) {

        return planType != null &&
                (planType.equalsIgnoreCase("5G Premium") ||
                 planType.equalsIgnoreCase("5G Basic"));
    }
}
