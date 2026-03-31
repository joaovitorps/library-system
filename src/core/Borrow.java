package core;

import java.time.LocalDate;

public class Borrow {
    private int id;
    private Book book;
    private String userName;
    private LocalDate borrowedAt;
    private LocalDate returnedAt = null;
}
