
package com.telecom.portal.repository;

import com.telecom.portal.model.Customer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

@Repository
public class CustomerRepository {

    private final Map<String, Customer> customers = new HashMap<>();

    public CustomerRepository(
        @Value("${telecom.customer.default-id}") String defaultCustomerId,
        @Value("${telecom.data.default-limit}") double defaultDataLimit,
        @Value("${telecom.plan.default-type}") String defaultPlanType)  {

        Customer customer = new Customer(
                defaultCustomerId,
                "Rahul Sharma",
                "+60123456789",
                defaultPlanType,
                defaultDataLimit,
                65.0,
                new BigDecimal("98.00"),
                "PAID"
        );

        customers.put(customer.getCustomerId(), customer);
    }

    public Optional<Customer> findByCustomerId(String customerId) {
        return Optional.ofNullable(customers.get(customerId));
    }
}
