package core;

import java.time.LocalDateTime;

public class Book {
    private int id;
    private String title;
    private Author author;
    private Boolean available = true;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
}
