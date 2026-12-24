package org.refactoring_kata.report_generator;

import java.util.List;

public class JsonReporter implements Reporter {

    @Override
    public String generate(List<Row> rows) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < rows.size(); i++) {
            Row r = rows.get(i);
            sb.append("{\"id\":").append(r.id())
                    .append(",\"name\":\"").append(r.name()).append("\"")
                    .append(",\"value\":").append(r.value()).append("}");
            if (i < rows.size() - 1) sb.append(",");
        }
        return sb.append("]").toString();
    }
}
