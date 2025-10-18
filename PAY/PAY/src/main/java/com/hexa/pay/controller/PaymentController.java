package com.hexa.pay.controller;

import com.hexa.pay.dto.PaymentDto;
import com.hexa.pay.model.Payment;
import com.hexa.pay.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/add/{customerId}")
    public Payment addPayment(@PathVariable int customerId,
                               @Valid @RequestBody PaymentDto paymentDto){
        return paymentService.addPayment(customerId, paymentDto);
    }





}
