
package com.telecom.portal;

import com.telecom.portal.model.Customer;
import com.telecom.portal.repository.CustomerRepository;
import com.telecom.portal.service.CustomerService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        CustomerRepository repository =
                new CustomerRepository(
                        "CUST1001",
                        100.0,
                        "5G Premium"
                );

        customerService = new CustomerService(repository);
    }

    @Test
    void shouldReturnCustomerForValidId() {
        Customer customer =
                customerService.getCustomer("CUST1001");

        assertEquals("Rahul Sharma", customer.getCustomerName());
    }

    @Test
    void shouldThrowExceptionForInvalidCustomerId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.getCustomer("INVALID001")
        );
    }

    @Test
    void shouldCalculateRemainingData() {
        double remaining =
                customerService.getRemainingData("CUST1001");

        assertEquals(35.0, remaining, 0.001);
    }

    @Test
    void shouldCalculateDataUsagePercentage() {
        double percentage =
                customerService.getDataUsagePercentage("CUST1001");

        assertEquals(65.0, percentage, 0.001);
    }

    @Test
    void shouldReturnBillingStatus() {
        String status =
                customerService.getBillingStatus("CUST1001");

        assertEquals("PAID", status);
    }

    @Test
    void shouldAcceptSupportedPlan() {
        assertTrue(customerService.isEligibleForPlan("5G Premium"));
        assertTrue(customerService.isEligibleForPlan("5G Basic"));
    }

    @Test
    void shouldRejectUnsupportedPlan() {
        assertFalse(customerService.isEligibleForPlan("3G Basic"));
    }

    @Test
    void shouldRejectNullPlan() {
        assertFalse(customerService.isEligibleForPlan(null));
    }
}
