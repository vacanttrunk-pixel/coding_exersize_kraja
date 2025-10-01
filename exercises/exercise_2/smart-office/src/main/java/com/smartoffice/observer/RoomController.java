package com.smartoffice.observer;

import com.smartoffice.config.OfficeConfig;
import com.smartoffice.model.DeviceStatus;
import com.smartoffice.model.Room;

import java.util.logging.Logger;

public class RoomController implements OccupancyObserver {
    private static final Logger LOGGER = Logger.getLogger(RoomController.class.getName());
    private final Room room;

    public RoomController(Room r) { this.room = r; }

    @Override
    public void onOccupancyChange(int newCount) {
        int threshold = OfficeConfig.getInstance().getOccupancyThreshold();
        DeviceStatus ds = room.getDeviceStatus();

        if (newCount >= threshold) {
            ds.setAcOn(true);
            ds.setLightsOn(true);
            LOGGER.info("Room " + room.id() + " devices ON");
        } else {
            ds.setAcOn(false);
            ds.setLightsOn(false);
            LOGGER.info("Room " + room.id() + " devices OFF");
        }
    }
}
