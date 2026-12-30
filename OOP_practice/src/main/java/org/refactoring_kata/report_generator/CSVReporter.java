package org.refactoring_kata.report_generator;

import java.util.List;

public class CSVReporter implements Reporter {
    @Override
    public String generate(List<Row> rows) {
        StringBuilder sb = new StringBuilder("id,name,value\n");
        for (Row r : rows) {
            sb.append(r.id()).append(",").append(r.name()).append(",").append(r.value()).append("\n");
        }
        return sb.toString();
    }
}
