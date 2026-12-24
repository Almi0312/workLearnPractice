package org.refactoring_kata.report_generator;

import java.util.List;
import java.util.Objects;

public class ReportGenerator {

    public ReportGenerator() {
    }

    public String generate(FileType type, List<Row> rows) {
        Objects.requireNonNull(rows, "Список должен быть заполненным");
        return type.getReporter().generate(rows);
    }

    public static void main(String[] args) {
        new ReportGenerator().generate(FileType.CSV, List.of(
                new Row(1, "name1", 1.0),
                new Row(2, "name2", 2.0),
                new Row(3, "name3", 3.0)));
    }
}