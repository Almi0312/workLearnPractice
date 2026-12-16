package org.refactoring_kata;

public class DiscountCalculator {

    public double calculateDiscount(Client type, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше 0");
        }
        return type.calculateDiscount(amount);
    }

    public enum Client {
        DEFAULT(1000, 0.05, 0.10),
        REGULAR(500, 0.10, 0.15),
        VIP {
            @Override
            public double calculateDiscount(double amount) {
                return amount * 0.20;
            }
        };

        private final double threshold;
        private final double baseRate;
        private final double premiumRate;

        Client(double threshold, double baseRate, double premiumRate) {
            this.threshold = threshold;
            this.baseRate = baseRate;
            this.premiumRate = premiumRate;
        }

        Client() {
            this(0, 0, 0);
        }

        public double calculateDiscount(double amount) {
            return amount > threshold ? amount * premiumRate : amount * baseRate;
        }
    }
}