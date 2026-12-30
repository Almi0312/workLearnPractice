## ReportGenerator — форматы отчёта в одном методе

Домен: экспорт данных в отчёт. 

Поддерживаются `CSV`, `HTML`, `JSON`. 

Каждый формат — своя структура (заголовки, разделители, скобки). Завтра — `XML`, `YAML`, `Markdown`.

```java
public class ReportGenerator {

    public String generate(String type, List<Row> rows) {
        StringBuilder sb = new StringBuilder();

        if (type.equals("CSV")) {
            sb.append("id,name,value\n");
            for (Row r : rows) {
                sb.append(r.id).append(",").append(r.name).append(",").append(r.value).append("\n");
            }
        } else if (type.equals("HTML")) {
            sb.append("<table><tr><th>ID</th><th>Name</th><th>Value</th></tr>");
            for (Row r : rows) {
                sb.append("<tr><td>").append(r.id).append("</td>")
                  .append("<td>").append(r.name).append("</td>")
                  .append("<td>").append(r.value).append("</td></tr>");
            }
            sb.append("</table>");
        } else if (type.equals("JSON")) {
            sb.append("[");
            for (int i = 0; i < rows.size(); i++) {
                Row r = rows.get(i);
                sb.append("{\"id\":").append(r.id)
                  .append(",\"name\":\"").append(r.name).append("\"")
                  .append(",\"value\":").append(r.value).append("}");
                if (i < rows.size() - 1) sb.append(",");
            }
            sb.append("]");
        } else {
            throw new IllegalArgumentException("Unknown type: " + type);
        }

        return sb.toString();
    }

    static class Row {
        int id;
        String name;
        double value;
    }
}
```