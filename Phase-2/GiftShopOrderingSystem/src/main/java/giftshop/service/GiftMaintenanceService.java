package giftshop.service;

import giftshop.entity.Coupon;
import giftshop.entity.Gift;
import giftshop.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.math.BigDecimal;

public class GiftMaintenanceService {

    // 1. Update Operation using EntityManager (find + merge)
    public static void updateGiftPriceAndStock(Integer giftId, BigDecimal newPrice, Integer newStock) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Gift gift = em.find(Gift.class, giftId);

            if (gift != null) {
                System.out.println("[UPDATE] Before -> Gift: " + gift.getGiftName()
                        + " | Price: " + gift.getPrice()
                        + " | Stock: " + gift.getStockQuantity());

                gift.setPrice(newPrice);
                gift.setStockQuantity(newStock);
                em.merge(gift);

                tx.commit();
                System.out.println("[UPDATE] After  -> Gift: " + gift.getGiftName()
                        + " | Price: " + gift.getPrice()
                        + " | Stock: " + gift.getStockQuantity());
            } else {
                System.out.println("[UPDATE] Gift with ID " + giftId + " not found.");
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("[UPDATE] Failed to update gift:");
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // 2. Delete Operation using EntityManager (find + remove)
    public static void deleteCouponById(Integer couponId) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Coupon coupon = em.find(Coupon.class, couponId);

            if (coupon != null) {
                String code = coupon.getCouponCode();
                em.remove(coupon);
                tx.commit();
                System.out.println("[DELETE] Coupon '" + code + "' (ID: " + couponId + ") deleted successfully.");
            } else {
                System.out.println("[DELETE] Coupon with ID " + couponId + " not found.");
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("[DELETE] Failed to delete coupon:");
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}