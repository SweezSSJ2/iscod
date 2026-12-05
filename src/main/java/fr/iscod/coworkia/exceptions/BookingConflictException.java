package fr.iscod.coworkia.exceptions;

import java.time.LocalDate;
import java.util.List;

public class BookingConflictException extends RuntimeException {

    private final List<LocalDate> dates;

    public BookingConflictException(List<LocalDate> dates) {
        super("Dates déjà réservées");
        this.dates = dates;
    }

    public List<LocalDate> getDates() { return dates; }
}
