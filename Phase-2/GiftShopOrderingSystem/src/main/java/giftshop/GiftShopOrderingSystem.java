package giftshop;

import giftshop.seed.DataSeeder;
import giftshop.util.JPAUtil;

public class GiftShopOrderingSystem {

    public static void main(String[] args) {
        System.out.println("=== Starting Gift Shop Ordering System ===");

        try {
            DataSeeder.seed();
            System.out.println("=== Process Completed Successfully ===");
        } catch (Exception e) {
            System.err.println("Application execution failed:");
            e.printStackTrace();
        } finally {
            JPAUtil.shutdown();
        }
    }
}