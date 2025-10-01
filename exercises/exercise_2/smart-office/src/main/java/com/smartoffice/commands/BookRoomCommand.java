package com.smartoffice.commands;

import com.smartoffice.service.BookingService;

public class BookRoomCommand implements Command {
    private final BookingService bookingService;
    private final int roomId;
    private final String start;
    private final int duration;

    public BookRoomCommand(BookingService bookingService, int roomId, String start, int duration) {
        this.bookingService = bookingService;
        this.roomId = roomId;
        this.start = start;
        this.duration = duration;
    }

    @Override
    public void execute() throws Exception {
        bookingService.bookRoom(roomId, start, duration);
    }
}
