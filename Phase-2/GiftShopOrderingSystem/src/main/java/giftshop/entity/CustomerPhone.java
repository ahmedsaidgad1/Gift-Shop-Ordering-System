package giftshop.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_phone")
public class CustomerPhone {

    @EmbeddedId
    private CustomerPhoneId id;

    @MapsId("customerId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    public CustomerPhone() {
    }

    public CustomerPhone(CustomerPhoneId id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }

    public CustomerPhoneId getId() {
        return id;
    }

    public void setId(CustomerPhoneId id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}