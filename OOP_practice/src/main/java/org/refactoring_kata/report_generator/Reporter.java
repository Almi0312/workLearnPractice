package org.refactoring_kata.report_generator;

import java.util.List;

public interface Reporter {

    String generate(List<Row> rows);
}
