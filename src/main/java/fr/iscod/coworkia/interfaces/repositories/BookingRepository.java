package fr.iscod.coworkia.interfaces.repositories;

import fr.iscod.coworkia.entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {

    @Query("select b.bookingDate from Booking b " +
            "where b.computer.id = :computerId and b.bookingDate in :dates")
    List<LocalDate> findBookedDates(UUID computerId, Collection<LocalDate> dates);

    @Query("select b.bookingDate from Booking b " +
            "where b.computer.id = :computerId and b.bookingDate >= :from " +
            "order by b.bookingDate")
    List<LocalDate> findBookedDatesFrom(UUID computerId, LocalDate from);

}
