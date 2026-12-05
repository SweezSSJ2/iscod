package fr.iscod.coworkia.services;

import fr.iscod.coworkia.entities.Booking;
import fr.iscod.coworkia.entities.Computer;
import fr.iscod.coworkia.entities.InternalUser;
import fr.iscod.coworkia.exceptions.BookingConflictException;
import fr.iscod.coworkia.exceptions.InvalidBookingException;
import fr.iscod.coworkia.exceptions.ResourceNotFoundException;
import fr.iscod.coworkia.interfaces.repositories.BookingRepository;
import fr.iscod.coworkia.interfaces.repositories.ComputerRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class BookingService {

    private static final long MAX_RANGE_DAYS = 366;

    private final ComputerRepository computerRepository;
    private final BookingRepository bookingRepository;
    private final Clock clock;

    public BookingService(ComputerRepository computerRepository, BookingRepository bookingRepository, Clock clock) {
        this.computerRepository = computerRepository;
        this.bookingRepository = bookingRepository;
        this.clock = clock;
    }

    @Transactional
    public List<Booking> book(InternalUser user, UUID computerId, Set<LocalDate> dates) {
        Computer computer = computerRepository.findById(computerId)
                .orElseThrow(() -> new ResourceNotFoundException("Computer", computerId));

        LocalDate today = LocalDate.now(clock);
        if (dates.stream().anyMatch(d -> d.isBefore(today))) {
            throw new InvalidBookingException("Impossible de réserver dans le passé");
        }

        List<LocalDate> taken = bookingRepository.findBookedDates(computerId, dates);
        if (!taken.isEmpty()) {
            throw new BookingConflictException(taken);
        }

        LocalDateTime now = LocalDateTime.now(clock);
        List<Booking> toSave = dates.stream()
                .map(d -> new Booking(user, computer, d, now))
                .toList();

        try {
            return bookingRepository.saveAllAndFlush(toSave);
        } catch (DataIntegrityViolationException e) {
            throw new BookingConflictException(List.copyOf(dates));
        }
    }

    @Transactional()
    public List<LocalDate> findBookedDatesFrom(UUID computerId, LocalDate from) {
        if (!computerRepository.existsById(computerId)) {
            throw new ResourceNotFoundException("Computer", computerId);
        }
        return bookingRepository.findBookedDatesFrom(computerId, from);
    }
}