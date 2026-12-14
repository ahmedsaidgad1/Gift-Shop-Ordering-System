package giftshop;

import giftshop.seed.DataSeeder;
import giftshop.service.GiftMaintenanceService;
import giftshop.util.JPAUtil;
import java.math.BigDecimal;

public class GiftShopOrderingSystem {

    public static void main(String[] args) {
        System.out.println("=== Starting Gift Shop Ordering System ===");

        try {
            DataSeeder.seed();

            System.out.println("\n=== Running Bonus Task 2: Update & Delete Operations ===");
            GiftMaintenanceService.updateGiftPriceAndStock(1, new BigDecimal("499.99"), 40);

            GiftMaintenanceService.deleteCouponById(2);

            System.out.println("=== Process Completed Successfully ===");
        } catch (Exception e) {
            System.err.println("Application execution failed:");
            e.printStackTrace();
        } finally {
            JPAUtil.shutdown();
        }
    }
}