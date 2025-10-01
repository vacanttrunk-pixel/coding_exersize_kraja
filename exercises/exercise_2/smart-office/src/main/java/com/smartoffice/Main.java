package com.smartoffice;

import com.smartoffice.commands.*;
import com.smartoffice.exception.SmartOfficeException;
import com.smartoffice.service.BookingService;
import com.smartoffice.service.RoomService;
import com.smartoffice.util.InputUtil;

import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    enum MenuAction { CONTINUE, EXIT }

    public static void main(String[] args) {
        LOGGER.info("Starting Smart Office Console Application (single-threaded).");
        RoomService roomService = new RoomService();
        BookingService bookingService = new BookingService(roomService);

        var scanner = InputUtil.getScanner();
        MenuAction action = MenuAction.CONTINUE;

        printHelp();

        while (action != MenuAction.EXIT) {
            bookingService.checkAndReleaseExpiredBookings(LocalDateTime.now());

            System.out.print("\nEnter command (or 'help'/'exit'): ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            try {
                if (line.equalsIgnoreCase("exit")) {
                    action = MenuAction.EXIT;
                    System.out.println("Exiting. Goodbye.");
                    continue;
                }
                if (line.equalsIgnoreCase("help")) {
                    printHelp();
                    continue;
                }

                String[] parts = line.split("\\s+");
                String cmd = parts[0].toLowerCase();

                switch (cmd) {
                    case "config" -> handleConfigCommand(parts, roomService);
                    case "block" -> handleBlockCommand(parts, bookingService);
                    case "cancel" -> handleCancelCommand(parts, bookingService);
                    case "add" -> handleAddCommand(parts, roomService, bookingService);
                    case "remove" -> handleRemoveCommand(parts, roomService, bookingService);
                    case "list" -> handleListCommand(parts, roomService, bookingService);
                    default -> System.out.println("Unknown command. Type 'help'.");
                }
            } catch (SmartOfficeException se) {
                System.out.println("Error: " + se.getMessage());
                LOGGER.log(Level.WARNING, "Operation failed: " + se.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                LOGGER.log(Level.SEVERE, "Unexpected error", e);
            }
        }

        InputUtil.closeScanner();
        LOGGER.info("Smart Office stopped.");
    }

    private static void printHelp() {
        System.out.println("\nSupported commands:");
        System.out.println("Config room count 3");
        System.out.println("Config room max capacity 1 10");
        System.out.println("Add occupant 1 2");
        System.out.println("Remove occupant 1 1");
        System.out.println("Block room 1 09:00 60");
        System.out.println("Cancel room 1");
        System.out.println("List rooms");
        System.out.println("List bookings");
        System.out.println("help | exit");
    }

    private static void handleConfigCommand(String[] parts, RoomService rs) throws Exception {
        if (parts.length >= 4 && parts[1].equalsIgnoreCase("room") && parts[2].equalsIgnoreCase("count")) {
            int n = Integer.parseInt(parts[3]);
            new ConfigureRoomsCommand(rs, n).execute();
            StringBuilder sb = new StringBuilder("Office configured with " + n + " meeting rooms:");
            for (int i = 1; i <= n; ++i) {
                if (i > 1) sb.append(",");
                sb.append("Room ").append(i);
            }
            System.out.println(sb);
        } else if (parts.length >= 6 && parts[1].equalsIgnoreCase("room") &&
                parts[2].equalsIgnoreCase("max") && parts[3].equalsIgnoreCase("capacity")) {
            int id = Integer.parseInt(parts[4]);
            int cap = Integer.parseInt(parts[5]);
            rs.setRoomCapacity(id, cap);
            System.out.println("Room " + id + " maximum capacity set to " + cap + ".");
        } else {
            System.out.println("Invalid config command.");
        }
    }

    private static void handleBlockCommand(String[] parts, BookingService bs) throws Exception {
        if (parts.length < 4) {
            System.out.println("Usage: Block roomId start(HH:mm) durationMinutes");
            return;
        }
        int roomId = Integer.parseInt(parts[1]);
        String start = parts[2];
        int dur = Integer.parseInt(parts[3]);
        Command book = new BookRoomCommand(bs, roomId, start, dur);
        try {
            book.execute();
            System.out.println("Room " + roomId + " booked from " + start + " for " + dur + " minutes.");
        } catch (SmartOfficeException se) {
            if (se.getMessage().contains("already booked")) {
                System.out.println("Room " + roomId + " is already booked during this time. Cannot book.");
            } else throw se;
        }
    }

    private static void handleCancelCommand(String[] parts, BookingService bs) throws Exception {
        if (parts.length < 2) {
            System.out.println("Usage: Cancel roomId");
            return;
        }
        int roomId = Integer.parseInt(parts[1]);
        try {
            new CancelBookingCommand(bs, roomId).execute();
            System.out.println("Booking for Room " + roomId + " cancelled successfully.");
        } catch (SmartOfficeException se) {
            System.out.println("Room " + roomId + " is not booked. Cannot cancel booking.");
        }
    }

    private static void handleAddCommand(String[] parts, RoomService rs, BookingService bs) throws Exception {
        if (parts.length < 4) {
            System.out.println("Usage: Add occupant roomId count");
            return;
        }
        int roomId = Integer.parseInt(parts[2]);
        int delta = Integer.parseInt(parts[3]);
        new AddOccupantCommand(rs, bs, roomId, delta).execute();
    }

    private static void handleRemoveCommand(String[] parts, RoomService rs, BookingService bs) throws Exception {
        if (parts.length < 4) {
            System.out.println("Usage: Remove occupant roomId count");
            return;
        }
        int roomId = Integer.parseInt(parts[2]);
        int delta = -Integer.parseInt(parts[3]);
        new AddOccupantCommand(rs, bs, roomId, delta).execute();
    }

    private static void handleListCommand(String[] parts, RoomService rs, BookingService bs) {
        if (parts.length >= 2 && parts[1].equalsIgnoreCase("rooms")) {
            rs.printRoomsStatus();
        } else if (parts.length >= 2 && parts[1].equalsIgnoreCase("bookings")) {
            bs.printAllBookings();
        } else {
            System.out.println("Usage: List rooms | List bookings");
        }
    }
}
