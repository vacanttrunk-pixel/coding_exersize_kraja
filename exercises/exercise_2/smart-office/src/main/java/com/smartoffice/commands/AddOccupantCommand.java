package com.smartoffice.commands;

import com.smartoffice.config.OfficeConfig;
import com.smartoffice.exception.SmartOfficeException;
import com.smartoffice.model.Room;
import com.smartoffice.service.BookingService;
import com.smartoffice.service.RoomService;

public class AddOccupantCommand implements Command {
    private final RoomService roomService;
    private final BookingService bookingService;
    private final int roomId;
    private final int delta;

    public AddOccupantCommand(RoomService roomService, BookingService bookingService, int roomId, int delta) {
        this.roomService = roomService;
        this.bookingService = bookingService;
        this.roomId = roomId;
        this.delta = delta;
    }

    @Override
    public void execute() throws SmartOfficeException {
        Room r = roomService.getRoom(roomId);
        if (r == null) throw new SmartOfficeException("Room " + roomId + " does not exist.");

        int oldCount = r.getOccupantCount();
        roomService.changeOccupancy(roomId, delta);
        int newCount = r.getOccupantCount();

        int threshold = OfficeConfig.getInstance().getOccupancyThreshold();

        if (oldCount < threshold && newCount >= threshold) {
            System.out.println("Room " + roomId + " is now occupied by " + newCount + " persons. AC and lights turned on.");
            bookingService.markBookingOccupiedIfAny(roomId);
        } else if (oldCount >= threshold && newCount < threshold) {
            System.out.println("Room " + roomId + " is now unoccupied. AC and lights turned off.");
        } else if (newCount < threshold) {
            System.out.println("Room " + roomId + " occupancy insufficient to mark as occupied.");
        }
    }
}
