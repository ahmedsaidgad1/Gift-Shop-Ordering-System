package giftshop.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class CustomerPhoneId implements Serializable {

    @Column(name = "customer_id")
    private Integer customerId;

    @Column(name = "phone", length = 20)
    private String phone;

    public CustomerPhoneId() {
    }

    public CustomerPhoneId(Integer customerId, String phone) {
        this.customerId = customerId;
        this.phone = phone;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CustomerPhoneId)) return false;
        CustomerPhoneId that = (CustomerPhoneId) o;
        return Objects.equals(customerId, that.customerId)
                && Objects.equals(phone, that.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId, phone);
    }
}