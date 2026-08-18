package co.edu.unisabana.servicea;

public class OrderResponse {

    private Long orderId;
    private String product;
    private Double amount;
    private Customer customer;

    public OrderResponse(
            Long orderId,
            String product,
            Double amount,
            Customer customer) {

        this.orderId = orderId;
        this.product = product;
        this.amount = amount;
        this.customer = customer;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getProduct() {
        return product;
    }

    public Double getAmount() {
        return amount;
    }

    public Customer getCustomer() {
        return customer;
    }
}