package co.edu.unisabana.servicea;


import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.Tracer;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class OrderService {

    private final CustomerClient customerClient;
    private final Tracer tracer;


    public OrderService(CustomerClient customerClient, Tracer tracer) {
        this.customerClient = customerClient;
        this.tracer = tracer;
    }

    public OrderResponse getOrder(Long orderId) {

        Long customerId = new Random().nextLong(4);
        Span span = tracer.spanBuilder("get_order")
                .startSpan();

        try (var ignored = span.makeCurrent()) {
            Customer customer = customerClient.getCustomer(customerId);
            span.setAttribute("order.id", orderId);
            span.setAttribute("customer.id", customerId);
            return new OrderResponse(
                    orderId,
                    "Laptop",
                    3500000.0,
                    customer
            );
        } finally {
            span.end();
        }

    }
}