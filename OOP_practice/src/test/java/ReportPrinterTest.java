import org.junit.jupiter.api.Test;
import org.refactoring_kata.ReportPrinter;
import org.refactoring_kata.ReportPrinter.ReportType;

import java.util.List;

public class ReportPrinterTest {


    @Test
    public void printTest() {
        List<String> stringList = List.of("One", "Two", "Three");
        List<Integer> integerList = List.of(1, 2, 3);

        ReportPrinter reportPrinter = new ReportPrinter();

        reportPrinter.printReport(ReportType.USER, stringList);
        reportPrinter.printReport(ReportType.PRODUCT, integerList);
    }
}
