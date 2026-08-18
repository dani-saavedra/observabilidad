package co.edu.unisabana.servicea;


import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CustomerClient {

    private final RestClient restClient;

    public CustomerClient(RestClient.Builder builder) {

        this.restClient = builder
                .baseUrl("http://service-b:8081")
                .build();
    }

    public Customer getCustomer(Long customerId) {

        return restClient
                .get()
                .uri("/customers/{id}", customerId)
                .retrieve()
                .body(Customer.class);
    }
}
