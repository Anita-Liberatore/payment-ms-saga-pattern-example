package org.backend.paymentms.service;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.backend.paymentms.model.OrderSagaEvent;

import java.util.function.Function;

@Service
public class PaymentService {

    @Bean
    public Function<OrderSagaEvent, OrderSagaEvent> processPayment() {
        return event -> {
            String finalStatus;
            String message;

            // Business Logic: Reject if amount > 1000
            if (event.amount() > 1000) {
                finalStatus = "REJECTED";
                message = "Insufficient funds: amount exceeds $1000 limit";
            } else {
                finalStatus = "SUCCESS";
                message = "Payment authorized successfully";
            }

            // The 'return' automatically sends the message to the 'payment-topic' via Spring Cloud Stream
            return new OrderSagaEvent(
                    event.orderId(),
                    event.customerId(),
                    event.amount(),
                    finalStatus,
                    message
            );
        };
    }
}
