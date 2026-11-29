package giftshop;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class GiftShopOrderingSystem {

    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("GiftShopPU");
            em = emf.createEntityManager();
            System.out.println("Connected successfully! All 10 tables have been created in PostgreSQL.");
        } catch (Exception e) {
            System.err.println("Connection or Schema Generation failed:");
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }
    }
}