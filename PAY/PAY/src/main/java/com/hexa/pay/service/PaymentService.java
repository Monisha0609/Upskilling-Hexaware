package com.hexa.pay.service;

import com.hexa.pay.dto.PaymentDto;
import com.hexa.pay.enums.PaymentMode;
import com.hexa.pay.model.Customer;
import com.hexa.pay.model.Payment;
import com.hexa.pay.repository.CustomerRepository;
import com.hexa.pay.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final CustomerRepository customerRepository;

    public PaymentService(PaymentRepository paymentRepository, CustomerRepository customerRepository) {
        this.paymentRepository = paymentRepository;
        this.customerRepository = customerRepository;
    }

    public Payment addPayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    public Payment addPayment(int customerId, PaymentDto paymentDto){
        //PaymentMode mode = PaymentMode.valueOf(paymentDto.getMode());
        Customer customer = customerRepository
                .findById(customerId)
                .orElseThrow(()->new RuntimeException("Customer not found"));

        Payment payment = new Payment();
        payment.setAmount(paymentDto.getAmount());
        payment.setMode(paymentDto.getMode());
        payment.setCustomer(customer);
        payment.setCreatedAt(paymentDto.getDateOfPayment());
        return paymentRepository.save(payment);
    }

    /*public List<Payment> getPaymentsBeforeDateAndAmount(int customerId, LocalDate date, double amount) {
        return paymentRepository.findByCustomerIdAndDateOfPaymentBeforeAndAmountGreaterThan(customerId, date, amount);
    }*/



}
