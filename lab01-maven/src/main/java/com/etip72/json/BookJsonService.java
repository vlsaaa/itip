package com.etip72.json;

import com.etip72.model.Book;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;

public class BookJsonService {

    private final ObjectMapper mapper;

    public BookJsonService() {
        this.mapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public String toJson(Book book) throws IOException {
        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(book);
    }

    public Book fromJson(String json) throws IOException {
        return mapper.readValue(json, Book.class);
    }
}
