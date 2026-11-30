package giftshop.seed;

import giftshop.entity.*;
import giftshop.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.math.BigDecimal;
import java.time.LocalDate;

public class DataSeeder {

    public static void seed() {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            // منع تكرار البيانات لو الداتابيز فيها بيانات فعلاً
            Long customerCount = em.createQuery("SELECT COUNT(c) FROM Customer c", Long.class).getSingleResult();
            if (customerCount > 0) {
                System.out.println("Database already seeded. Skipping DataSeeder.");
                return;
            }

            tx.begin();

            // 1. Categories
            Category flowers = new Category();
            flowers.setCategoryName("Flowers & Bouquets");
            flowers.setCategoryDescription("Fresh flower arrangements and luxury bouquets");
            em.persist(flowers);

            Category watches = new Category();
            watches.setCategoryName("Watches & Accessories");
            watches.setCategoryDescription("Classic and smart watches for special occasions");
            em.persist(watches);

            Category boxes = new Category();
            boxes.setCategoryName("Chocolate & Gift Boxes");
            boxes.setCategoryDescription("Assorted premium chocolates and curated gift hampers");
            em.persist(boxes);

            // 2. Customers
            Customer c1 = new Customer();
            c1.setFirstName("Omar");
            c1.setLastName("Khaled");
            c1.setEmail("omar.khaled@example.com");
            c1.setCity("Cairo");
            c1.setStreet("Tahrir Street");
            c1.setBuildingNum("15A");
            c1.setRegistrationDate(LocalDate.now().minusDays(20));
            em.persist(c1);

            Customer c2 = new Customer();
            c2.setFirstName("Salma");
            c2.setLastName("Mahmoud");
            c2.setEmail("salma.mahmoud@example.com");
            c2.setCity("Alexandria");
            c2.setStreet("Fouad Street");
            c2.setBuildingNum("42");
            c2.setRegistrationDate(LocalDate.now().minusDays(10));
            em.persist(c2);

            // 3. Customer Phones (Composite Key)
            CustomerPhone p1 = new CustomerPhone();
            p1.setId(new CustomerPhoneId(c1.getCustomerId(), "01012345678"));
            p1.setCustomer(c1);
            em.persist(p1);

            CustomerPhone p2 = new CustomerPhone();
            p2.setId(new CustomerPhoneId(c1.getCustomerId(), "01198765432"));
            p2.setCustomer(c1);
            em.persist(p2);

            CustomerPhone p3 = new CustomerPhone();
            p3.setId(new CustomerPhoneId(c2.getCustomerId(), "01234567890"));
            p3.setCustomer(c2);
            em.persist(p3);

            // 4. Coupons
            Coupon welcomeCoupon = new Coupon();
            welcomeCoupon.setCouponCode("WELCOME15");
            welcomeCoupon.setDiscountType("percentage");
            welcomeCoupon.setDiscountValue(new BigDecimal("15.00"));
            welcomeCoupon.setMinimumOrderAmount(new BigDecimal("200.00"));
            welcomeCoupon.setUsageLimit(100);
            welcomeCoupon.setStartDate(LocalDate.now().minusDays(5));
            welcomeCoupon.setExpiryDate(LocalDate.now().plusDays(30));
            em.persist(welcomeCoupon);

            Coupon fixedCoupon = new Coupon();
            fixedCoupon.setCouponCode("GIFT50");
            fixedCoupon.setDiscountType("fixed");
            fixedCoupon.setDiscountValue(new BigDecimal("50.00"));
            fixedCoupon.setMinimumOrderAmount(new BigDecimal("300.00"));
            fixedCoupon.setUsageLimit(50);
            fixedCoupon.setStartDate(LocalDate.now().minusDays(2));
            fixedCoupon.setExpiryDate(LocalDate.now().plusDays(15));
            em.persist(fixedCoupon);

            // 5. Gifts
            Gift g1 = new Gift();
            g1.setGiftName("Red Roses Luxury Bouquet");
            g1.setPrice(new BigDecimal("450.00"));
            g1.setDescription("24 fresh red roses wrapped in satin ribbon");
            g1.setStockQuantity(30);
            g1.setCategory(flowers);
            em.persist(g1);

            Gift g2 = new Gift();
            g2.setGiftName("Classic Leather Watch");
            g2.setPrice(new BigDecimal("1200.00"));
            g2.setDescription("Water-resistant stainless steel case with brown leather strap");
            g2.setStockQuantity(15);
            g2.setCategory(watches);
            em.persist(g2);

            Gift g3 = new Gift();
            g3.setGiftName("Belgian Chocolate Box");
            g3.setPrice(new BigDecimal("350.00"));
            g3.setDescription("36 pieces of assorted dark and milk Belgian chocolates");
            g3.setStockQuantity(40);
            g3.setCategory(boxes);
            em.persist(g3);

            // 6. Orders
            Orders o1 = new Orders();
            o1.setOrderDate(LocalDate.now().minusDays(3));
            o1.setOrderStatus("delivered");
            o1.setShippingCity("Cairo");
            o1.setShippingStreet("Abbas El Akkad");
            o1.setShippingBuildingNum("88");
            o1.setCustomer(c1);
            o1.setCoupon(welcomeCoupon);
            em.persist(o1);

            Orders o2 = new Orders();
            o2.setOrderDate(LocalDate.now());
            o2.setOrderStatus("processing");
            o2.setShippingCity("Alexandria");
            o2.setShippingStreet("Smouha Street");
            o2.setShippingBuildingNum("12");
            o2.setCustomer(c2);
            o2.setCoupon(null);
            em.persist(o2);

            // 7. Order Items
            OrderItem item1 = new OrderItem();
            item1.setOrders(o1);
            item1.setGift(g1);
            item1.setQuantity(1);
            item1.setUnitPrice(new BigDecimal("450.00"));
            em.persist(item1);

            OrderItem item2 = new OrderItem();
            item2.setOrders(o1);
            item2.setGift(g3);
            item2.setQuantity(1);
            item2.setUnitPrice(new BigDecimal("350.00"));
            em.persist(item2);

            OrderItem item3 = new OrderItem();
            item3.setOrders(o2);
            item3.setGift(g2);
            item3.setQuantity(1);
            item3.setUnitPrice(new BigDecimal("1200.00"));
            em.persist(item3);

            // 8. Customizations
            Customization cust1 = new Customization();
            cust1.setOrderItem(item1);
            cust1.setCustomizationType("Greeting Card");
            cust1.setWrappingStyle("Gold Velvet");
            cust1.setPersonalizedText("Happy Birthday! Wishing you all the best.");
            cust1.setAdditionalCost(new BigDecimal("30.00"));
            em.persist(cust1);

            Customization cust2 = new Customization();
            cust2.setOrderItem(item2);
            cust2.setCustomizationType("Gift Wrapping");
            cust2.setWrappingStyle("Silver Premium");
            cust2.setPersonalizedText("Best wishes!");
            cust2.setAdditionalCost(new BigDecimal("20.00"));
            em.persist(cust2);

            // 9. Payments
            Payment pay1 = new Payment();
            pay1.setOrders(o1);
            pay1.setPaymentDate(LocalDate.now().minusDays(3));
            pay1.setPaymentMethod("credit card");
            pay1.setPaymentStatus("success");
            pay1.setAmount(new BigDecimal("710.00"));
            em.persist(pay1);

            Payment pay2 = new Payment();
            pay2.setOrders(o2);
            pay2.setPaymentDate(LocalDate.now());
            pay2.setPaymentMethod("cash on delivery");
            pay2.setPaymentStatus("pending");
            pay2.setAmount(new BigDecimal("1200.00"));
            em.persist(pay2);

            // 10. Deliveries
            Delivery del1 = new Delivery();
            del1.setOrders(o1);
            del1.setDeliveryDate(LocalDate.now().minusDays(1));
            del1.setDeliveryStatus("delivered");
            del1.setDeliveryFee(new BigDecimal("50.00"));
            del1.setTrackingNumber("TRK-2026-1001");
            em.persist(del1);

            Delivery del2 = new Delivery();
            del2.setOrders(o2);
            del2.setDeliveryDate(LocalDate.now().plusDays(2));
            del2.setDeliveryStatus("in transit");
            del2.setDeliveryFee(new BigDecimal("60.00"));
            del2.setTrackingNumber("TRK-2026-1002");
            em.persist(del2);

            tx.commit();
            System.out.println("All 10 tables have been seeded successfully!");

        } catch (Exception e) {
            if (tx.isActive()) {
                try {
                    tx.rollback();
                    System.err.println("Data seeding transaction rolled back.");
                } catch (Exception rollbackError) {
                    e.addSuppressed(rollbackError);
                    System.err.println("Failed to roll back the data seeding transaction.");
                }
            }

            System.err.println("Data seeding failed.");
            throw new IllegalStateException("Could not seed the Gift Shop database.", e);
        } finally {
            em.close();
        }
    }
}