package com.smartoffice.observer;

import com.smartoffice.model.Room;

import java.util.ArrayList;
import java.util.List;

public class OccupancySensor {
    private final Room room;
    private final List<OccupancyObserver> observers = new ArrayList<>();

    public OccupancySensor(Room r) {
        this.room = r;
        observers.add(new RoomController(r));
    }

    public void notifyObservers(int newCount) {
        for (OccupancyObserver o : observers) {
            o.onOccupancyChange(newCount);
        }
    }
}
