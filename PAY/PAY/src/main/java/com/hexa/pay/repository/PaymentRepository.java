package com.hexa.pay.repository;

import com.hexa.pay.enums.PaymentMode;
import com.hexa.pay.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Integer> {

  /* List<Payment>findByCustomerIdAndMode(int customerId, PaymentMode mode);
*/

    /*List<Payment> findByCustomerIdAndDateOfPaymentBeforeAndAmountGreaterThan(
            int customerId, LocalDate date, double amount
    );*/
}
