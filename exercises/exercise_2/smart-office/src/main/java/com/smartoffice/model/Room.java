package com.smartoffice.model;

public class Room {
    private final int id;
    private int capacity;
    private int occupantCount;
    private DeviceStatus deviceStatus;

    public Room(int id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.occupantCount = 0;
        this.deviceStatus = new DeviceStatus();
    }

    public int id() { return id; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getOccupantCount() { return occupantCount; }
    public void setOccupantCount(int count) { this.occupantCount = count; }

    public DeviceStatus getDeviceStatus() { return deviceStatus; }
    public void setDeviceStatus(DeviceStatus ds) { this.deviceStatus = ds; }
}
