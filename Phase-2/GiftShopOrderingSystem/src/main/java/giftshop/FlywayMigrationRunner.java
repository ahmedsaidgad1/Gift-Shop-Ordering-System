package giftshop;

import org.flywaydb.core.Flyway;

public class FlywayMigrationRunner {

    public static void main(String[] args) {
        System.out.println("=== Starting Flyway Schema Migration ===");

        Flyway flyway = Flyway.configure()
                .dataSource("jdbc:postgresql://localhost:5432/gift_shop_flyway", "postgres", "Your_Password")
                .locations("classpath:db/migration")
                .load();

        var result = flyway.migrate();

        System.out.println("Migrations executed successfully: " + result.migrationsExecuted);
        System.out.println("Current schema version: " + result.targetSchemaVersion);
    }
}