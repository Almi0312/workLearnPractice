## TextEditor с undo — абстракция операции как объекта(Бонус)

### Домен

Текстовый редактор.

Есть три операции:

- вставить текст в позицию курсора,
- удалить N символов,
- переместить курсор.

Нужен undo (отменить последнее действие) и redo (повторить отменённое).

```java
import java.util.ArrayList;
import java.util.List;

public class TextEditor {

    private StringBuilder content = new StringBuilder();
    private int cursor = 0;
    private final List<String> undoStack = new ArrayList<>();
    private final List<String> redoStack = new ArrayList<>();

    public void insert(String text) {
        undoStack.add(content.toString());   // сохраняем весь документ
        content.insert(cursor, text);
        cursor += text.length();
        redoStack.clear();
    }

    public void delete(int length) {
        undoStack.add(content.toString());   // снова весь документ
        content.delete(cursor, cursor + length);
        redoStack.clear();
    }

    public void moveCursor(int position) {
        // курсор не сохраняется — undo его не восстановит
        cursor = position;
    }

    public void undo() {
        if (undoStack.isEmpty()) return;
        redoStack.add(content.toString());
        content = new StringBuilder(undoStack.remove(undoStack.size() - 1));
    }

    public void redo() {
        if (redoStack.isEmpty()) return;
        undoStack.add(content.toString());
        content = new StringBuilder(redoStack.remove(redoStack.size() - 1));
    }

    public String getContent() {
        return content.toString();
    }

    public int getCursor() {
        return cursor;
    }
}
```

### Проблемы, которые надо решить

1. Undo хранит полный снимок документа — на каждый чих. Документ 100 КБ, операций 1000 — это 100 МБ в памяти. Undo
   должен не зависеть от размера документа. Каждая операция должна хранить столько, сколько нужно для её отмены, а не
   всё состояние целиком.
2. moveCursor не откатывается вообще — операция есть, undo для неё нет. Позиция курсора при undo должна
   восстанавливаться тоже.
3. Операции не знают, как себя отменить. undo() сейчас откатывает всё до последнего снимка, но что именно было сделано —
   неизвестно. Каждая операция должна уметь «сделать» и «отменить себя».
4. Нет композиции. Если завтра появится «вставить шаблон» (это, по сути, несколько insert подряд), undo должен
   откатывать всю операцию целиком, а не последний символ. Аналогично — paste, «удалить слово» и т.д.

### На что смотреть (линзы)

- Что общего у трёх операций? Все они меняют состояние редактора. Но каждая по-разному. Как это выразить в коде — и не
  превратить в if (type == INSERT) ... else if (type == DELETE) ...?
- Сколько данных нужно каждой операции для отмены? Insert — позиция и текст. Delete — позиция и удалённый текст.
  MoveCursor — старая позиция. Что это говорит об абстракции?
- Кто хранит состояние для undo — операция, редактор или отдельный объект? Если операция — то как она его получает и как
  возвращает?
- Как undo и redo связаны? Undo — это тоже операция? Или отдельный механизм? Что делает undo после undo? Что делает redo
  после нового действия?
- Как добавить композитную операцию (несколько действий — один undo)? Что должно быть в абстракции, чтобы это стало
  возможным без изменения существующего кода?
- Что делать с ошибками? delete(1000) при документе из 10 символов — что происходит? Undo после провалившейся операции —
  что должен сделать?
- StringBuilder content — мутабельное поле. Как undo восстанавливает состояние — через замену content целиком или через
  обратные операции? Влияет ли это на производительность?

#### пример реализации

Смотри по шагам.

```text
Начали с "" (курсор 0).

insert("hello"):

undoStack.add("") — сохранили состояние до

content = "hello"

redoStack.clear()

insert(" world"):

undoStack.add("hello") — сохранили состояние до

content = "hello world"

redoStack.clear()

undo():

redoStack.add("hello world") — сохранили текущее (чтобы можно было вернуться)

content = undoStack.removeLast() → "hello"

undo():

redoStack.add("hello")

content = ""

redo():

undoStack.add("")

content = redoStack.removeLast() → "hello"
```
