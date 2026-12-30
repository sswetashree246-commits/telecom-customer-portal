
package com.telecom.portal.model;

import java.math.BigDecimal;

public class Customer {

    private String customerId;
    private String customerName;
    private String mobileNumber;
    private String planType;
    private double dataLimit;
    private double dataUsed;
    private BigDecimal monthlyBill;
    private String paymentStatus;

    public Customer() {
    }

    public Customer(String customerId, String customerName,
                    String mobileNumber, String planType,
                    double dataLimit, double dataUsed,
                    BigDecimal monthlyBill, String paymentStatus) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.planType = planType;
        this.dataLimit = dataLimit;
        this.dataUsed = dataUsed;
        this.monthlyBill = monthlyBill;
        this.paymentStatus = paymentStatus;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getPlanType() {
        return planType;
    }

    public double getDataLimit() {
        return dataLimit;
    }

    public double getDataUsed() {
        return dataUsed;
    }

    public BigDecimal getMonthlyBill() {
        return monthlyBill;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
}
