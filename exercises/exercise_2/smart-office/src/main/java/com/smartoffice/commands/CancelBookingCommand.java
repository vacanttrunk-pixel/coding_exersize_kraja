package com.smartoffice.commands;

import com.smartoffice.service.BookingService;

public class CancelBookingCommand implements Command {
    private final BookingService bookingService;
    private final int roomId;

    public CancelBookingCommand(BookingService bs, int roomId) {
        this.bookingService = bs;
        this.roomId = roomId;
    }

    @Override
    public void execute() throws Exception {
        bookingService.cancelBooking(roomId);
    }
}
