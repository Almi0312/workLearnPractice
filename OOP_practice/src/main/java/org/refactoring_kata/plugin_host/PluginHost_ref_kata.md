## PluginHost — расширяемость без перекомпиляции

Домен: хост для плагинов. 

Плагины реализуют интерфейс Plugin, но могут иметь разные зависимости и разные точки входа.

Хост должен:
- поддерживать их жизненный цикл (init/start/stop);
- изолировать сбои (один упавший плагин не должен валить хост);
- позволять подключать новые плагины без изменения кода хоста.

```java
public class PluginHost {

    private final List<Plugin> plugins = new ArrayList<>();
    private final Map<String, Plugin> byName = new HashMap<>();

    public void add(Plugin plugin) {
        plugins.add(plugin);
        byName.put(plugin.name(), plugin);
    }

    public void startAll() {
        for (Plugin p : plugins) {
            p.start();
        }
    }

    public void stopAll() {
        for (Plugin p : plugins) {
            p.stop();
        }
    }

    public Plugin getByName(String name) {
        return byName.get(name);
    }

    public void runAll() {
        for (Plugin p : plugins) {
            p.run();
        }
    }

    public interface Plugin {
        String name();
        void start();
        void stop();
        void run();
    }
}
```