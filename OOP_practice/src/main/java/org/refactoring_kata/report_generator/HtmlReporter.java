package org.refactoring_kata.report_generator;

import java.util.List;

public class HtmlReporter implements Reporter {

    @Override
    public String generate(List<Row> rows) {
        StringBuilder sb = new StringBuilder("<table><tr><th>ID</th><th>Name</th><th>Value</th></tr>");
        for (Row r : rows) {
            sb.append("<tr><td>").append(r.id()).append("</td>")
                    .append("<td>").append(r.name()).append("</td>")
                    .append("<td>").append(r.value()).append("</td></tr>");
        }
        return sb.append("</table>").toString();
    }
}
