package org.refactoring_kata.user_manager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Logger {
    private final List<String> logs;

    public Logger() {
        logs = new ArrayList<>();
    }

    public void info(String info, Object ... params) {
        Objects.requireNonNull(info, "Переданный лог не должен быть пустым");
        logs.add(info.formatted(params));
    }

    public void printAllLog() {
        for (String l : logs) {
            System.out.println(l);
        }
    }

    public List<String> getLogs() {
        return Collections.unmodifiableList(logs);
    }
}
