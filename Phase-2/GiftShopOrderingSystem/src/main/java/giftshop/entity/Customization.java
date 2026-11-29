package giftshop.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import java.math.BigDecimal;

@Entity
@Table(name = "customization")
@Check(constraints = "additional_cost >= 0")
public class Customization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customization_id")
    private Integer customizationId;

    @Column(name = "customization_type", length = 50)
    private String customizationType;

    @Column(name = "personalized_text", columnDefinition = "TEXT")
    private String personalizedText;

    @Column(name = "wrapping_style", length = 50)
    private String wrappingStyle;

    @Column(name = "additional_cost", precision = 10, scale = 2)
    private BigDecimal additionalCost = BigDecimal.ZERO;

    @ManyToOne
    @JoinColumn(name = "order_item_id", nullable = false)
    private OrderItem orderItem;

    public Customization() {}

    public Integer getCustomizationId() { return customizationId; }
    public void setCustomizationId(Integer customizationId) { this.customizationId = customizationId; }

    public String getCustomizationType() { return customizationType; }
    public void setCustomizationType(String customizationType) { this.customizationType = customizationType; }

    public String getPersonalizedText() { return personalizedText; }
    public void setPersonalizedText(String personalizedText) { this.personalizedText = personalizedText; }

    public String getWrappingStyle() { return wrappingStyle; }
    public void setWrappingStyle(String wrappingStyle) { this.wrappingStyle = wrappingStyle; }

    public BigDecimal getAdditionalCost() { return additionalCost; }
    public void setAdditionalCost(BigDecimal additionalCost) { this.additionalCost = additionalCost; }

    public OrderItem getOrderItem() { return orderItem; }
    public void setOrderItem(OrderItem orderItem) { this.orderItem = orderItem; }
}
