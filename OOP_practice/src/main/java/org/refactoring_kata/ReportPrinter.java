package org.refactoring_kata;

import java.util.List;

public class ReportPrinter {

    public void printReport(ReportType reportType, List<?> data) {
        System.out.println("=== " + reportType.getTitle() + " REPORT ===");
        System.out.println("Total " + reportType.getTotalLabel() + ": " + data.size());
        printListData(data);
        System.out.println("=====================");
    }

    private void printListData(List<?> data) {
        int index = 1;
        for (Object object : data) {
            System.out.println(index++ + ". " + object);
        }
    }

    public enum ReportType {
        USER("USER", "users"),
        PRODUCT("PRODUCT", "products");

        private final String title;
        private final String totalLabel;

        ReportType(String title, String totalLabel) {
            this.title = title;
            this.totalLabel = totalLabel;
        }

        public String getTitle() {
            return title;
        }

        public String getTotalLabel() {
            return totalLabel;
        }
    }
}