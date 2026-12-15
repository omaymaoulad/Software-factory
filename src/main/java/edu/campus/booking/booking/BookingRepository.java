package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("""
            select (count(b) > 0) from Booking b
            where b.room = :room
              and b.date = :date
              and b.status = edu.campus.booking.booking.BookingStatus.ACTIVE
              and b.startTime < :endTime
              and :startTime < b.endTime
            """)
    boolean existsOverlappingBooking(@Param("room") Room room,
                                     @Param("date") LocalDate date,
                                     @Param("startTime") LocalTime startTime,
                                     @Param("endTime") LocalTime endTime);

    @Query("""
            select b from Booking b
            join fetch b.user
            where b.room = :room
              and b.status = edu.campus.booking.booking.BookingStatus.ACTIVE
              and (b.date > :today or (b.date = :today and b.endTime >= :nowTime))
            order by b.date, b.startTime
            """)
    List<Booking> findBookingsNotEndedForRoom(@Param("room") Room room,
                                              @Param("today") LocalDate today,
                                              @Param("nowTime") LocalTime nowTime);

    @Query("""
            select b from Booking b
            join fetch b.user
            where b.room = :room
              and b.status = edu.campus.booking.booking.BookingStatus.ACTIVE
              and b.date = :date
            order by b.startTime
            """)
    List<Booking> findActiveBookingsForRoomOnDate(@Param("room") Room room, @Param("date") LocalDate date);
}
