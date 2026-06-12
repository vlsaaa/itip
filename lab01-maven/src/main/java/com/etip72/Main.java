package com.etip72;

import com.etip72.json.BookJsonService;
import com.etip72.model.Book;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;

public final class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    private Main() {
    }

    public static void main(String[] args) throws Exception {
        log.info("Запуск лабораторной работы Maven");

        Book book = new Book(
                "Инструмент сборки Maven",
                "Учебный курс",
                320,
                LocalDate.of(2024, 9, 1)
        );

        BookJsonService jsonService = new BookJsonService();
        String json = jsonService.toJson(book);
        log.info("Сериализация в JSON:\n{}", json);

        Book restored = jsonService.fromJson(json);
        log.info("Десериализация: автор={}, название={}", restored.getAuthor(), restored.getTitle());
    }
}
