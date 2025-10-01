package com.smartoffice.service;

import com.smartoffice.exception.SmartOfficeException;
import com.smartoffice.model.Room;
import com.smartoffice.observer.OccupancySensor;

import java.util.HashMap;
import java.util.Map;

public class RoomService {
    private final Map<Integer, Room> rooms = new HashMap<>();
    private final Map<Integer, OccupancySensor> sensors = new HashMap<>();

    public void configureRooms(int count) {
        rooms.clear();
        sensors.clear();
        for (int i = 1; i <= count; i++) {
            Room r = new Room(i, 5);
            rooms.put(i, r);
            sensors.put(i, new OccupancySensor(r));
        }
    }

    public void setRoomCapacity(int roomId, int capacity) throws SmartOfficeException {
        Room r = getRoom(roomId);
        if (r == null) throw new SmartOfficeException("Room " + roomId + " does not exist.");
        r.setCapacity(capacity);
    }

    public Room getRoom(int id) { return rooms.get(id); }

    public void changeOccupancy(int roomId, int delta) throws SmartOfficeException {
        Room r = getRoom(roomId);
        if (r == null) throw new SmartOfficeException("Room " + roomId + " does not exist.");
        int newCount = r.getOccupantCount() + delta;
        if (newCount < 0) newCount = 0;
        if (newCount > r.getCapacity()) throw new SmartOfficeException("Exceeds capacity for Room " + roomId);
        r.setOccupantCount(newCount);
        sensors.get(roomId).notifyObservers(newCount);
    }

    public void printRoomsStatus() {
        rooms.values().forEach(r ->
            System.out.println("Room " + r.id() + ": Capacity=" + r.getCapacity() + ", Occupants=" + r.getOccupantCount())
        );
    }
}
