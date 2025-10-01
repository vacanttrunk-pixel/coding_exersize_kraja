package com.smartoffice.service;

import com.smartoffice.exception.SmartOfficeException;
import com.smartoffice.model.Booking;
import com.smartoffice.model.Room;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class BookingService {
    private static final Logger LOGGER = Logger.getLogger(BookingService.class.getName());
    private final RoomService roomService;
    private final List<Booking> bookings = new ArrayList<>();

    public BookingService(RoomService rs) {
        this.roomService = rs;
    }

    public void bookRoom(int roomId, String startInput, int durationMinutes) throws SmartOfficeException {
        Room room = roomService.getRoom(roomId);
        if (room == null) throw new SmartOfficeException("Room " + roomId + " does not exist.");
        if (durationMinutes <= 0) throw new SmartOfficeException("Duration must be positive.");

        LocalDateTime start = parseStart(startInput);
        LocalDateTime end = start.plusMinutes(durationMinutes);

        for (Booking b : bookings) {
            if (!b.isActive()) continue;
            if (b.getRoomId() == roomId && b.overlaps(start, end)) {
                throw new SmartOfficeException("Room already booked during this time: " + b);
            }
        }

        Booking booking = new Booking(roomId, start, end);
        bookings.add(booking);
        LOGGER.info("Booking created: " + booking);
    }

    public void cancelBooking(int roomId) throws SmartOfficeException {
        for (Booking b : bookings) {
            if (b.getRoomId() == roomId && b.isActive()) {
                b.deactivate();
                LOGGER.info("Booking cancelled: " + b);
                return;
            }
        }
        throw new SmartOfficeException("No active booking for room " + roomId);
    }

    public void markBookingOccupiedIfAny(int roomId) {
        LocalDateTime now = LocalDateTime.now();
        for (Booking b : bookings) {
            if (b.getRoomId() == roomId && b.isActive() && !b.isOccupied()
                    && !now.isBefore(b.getStart()) && !now.isAfter(b.getEnd())) {
                b.setOccupied(true);
                LOGGER.info("Booking marked as occupied: " + b);
            }
        }
    }

    public void checkAndReleaseExpiredBookings(LocalDateTime now) {
        for (Booking b : bookings) {
            if (b.isActive() && now.isAfter(b.getEnd())) {
                b.deactivate();
                LOGGER.info("Booking expired: " + b);
            }
        }
    }

    public void printAllBookings() {
        bookings.stream().filter(Booking::isActive).forEach(System.out::println);
    }

    private LocalDateTime parseStart(String input) {
        try {
            if (input.contains(":") && !input.contains("-")) {
                return LocalDateTime.now().withHour(Integer.parseInt(input.split(":")[0]))
                        .withMinute(Integer.parseInt(input.split(":")[1])).withSecond(0).withNano(0);
            }
            return LocalDateTime.parse(input, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        } catch (Exception e) {
            return LocalDateTime.now();
        }
    }
}
