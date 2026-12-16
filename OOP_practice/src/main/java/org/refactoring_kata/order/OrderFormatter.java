package org.refactoring_kata.order;

public class OrderFormatter {

        private static final double TAX_RATE = 0.2;

        public String generateReceipt(Order order) {
            double total = order.price() * order.quantity();
            double tax = total * TAX_RATE;
            double finalTotal = total + tax;
            StringBuilder receipt = new StringBuilder()
                    .append("Customer: ").append(order.customerName())
                    .append("\nPrice per item: ").append(order.price())
                    .append("\nQuantity: ").append(order.quantity())
                    .append("\nSubtotal: ").append(total)
                    .append("\nTax (").append(TAX_RATE * 100).append("%): ").append(tax)
                    .append("\nTotal: ").append(finalTotal);
            if (order.isPaid()) {
                receipt.append("Status: PAID\n");
            } else {
                receipt.append("Status: UNPAID\n");
            }
            return receipt.toString();
        }
    }