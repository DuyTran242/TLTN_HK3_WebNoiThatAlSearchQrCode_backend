package vn.duyit.webhomeliving_backend.service;

import org.springframework.stereotype.Service;
import vn.duyit.webhomeliving_backend.entity.Payment;
import vn.duyit.webhomeliving_backend.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment savePayment(Payment payment){
        return paymentRepository.save(payment);
    }

}