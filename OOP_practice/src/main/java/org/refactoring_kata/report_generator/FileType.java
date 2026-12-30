package org.refactoring_kata.report_generator;

public enum FileType {
    CSV(new CSVReporter()),
    HTML(new HtmlReporter()),
    JSON(new JsonReporter());

    private final Reporter reporter;

    FileType(Reporter reporter) {
        this.reporter = reporter;
    }

    public Reporter getReporter() {
        return reporter;
    }
}
