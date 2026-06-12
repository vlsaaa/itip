package com.etip72.json;

import com.etip72.model.Book;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookJsonServiceTest {

    @Test
    void roundTripJson() throws Exception {
        Book original = new Book("Test", "Author", 100, LocalDate.of(2020, 1, 1));
        BookJsonService service = new BookJsonService();
        Book restored = service.fromJson(service.toJson(original));
        assertEquals(original.getTitle(), restored.getTitle());
        assertEquals(original.getAuthor(), restored.getAuthor());
        assertEquals(original.getPages(), restored.getPages());
        assertEquals(original.getPublishedAt(), restored.getPublishedAt());
    }
}
