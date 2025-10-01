package com.smartoffice.model;

import java.time.LocalDateTime;

public class Booking {
    private final int roomId;
    private final LocalDateTime start;
    private final LocalDateTime end;
    private boolean active = true;
    private boolean occupied = false;

    public Booking(int roomId, LocalDateTime start, LocalDateTime end) {
        this.roomId = roomId;
        this.start = start;
        this.end = end;
    }

    public int getRoomId() { return roomId; }
    public LocalDateTime getStart() { return start; }
    public LocalDateTime getEnd() { return end; }
    public boolean isActive() { return active; }
    public void deactivate() { this.active = false; }
    public boolean isOccupied() { return occupied; }
    public void setOccupied(boolean val) { this.occupied = val; }

    public boolean overlaps(LocalDateTime s, LocalDateTime e) {
        return start.isBefore(e) && end.isAfter(s);
    }

    @Override
    public String toString() {
        return "Booking(Room " + roomId + " from " + start + " to " + end + ")";
    }
}
