package com.smartoffice.commands;

import com.smartoffice.service.RoomService;

public class ConfigureRoomsCommand implements Command {
    private final RoomService roomService;
    private final int count;

    public ConfigureRoomsCommand(RoomService rs, int count) {
        this.roomService = rs;
        this.count = count;
    }

    @Override
    public void execute() {
        roomService.configureRooms(count);
    }
}
