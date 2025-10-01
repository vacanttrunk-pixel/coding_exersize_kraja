package com.smartoffice.model;

public class DeviceStatus {
    private boolean acOn;
    private boolean lightsOn;

    public boolean isAcOn() { return acOn; }
    public void setAcOn(boolean acOn) { this.acOn = acOn; }

    public boolean isLightsOn() { return lightsOn; }
    public void setLightsOn(boolean lightsOn) { this.lightsOn = lightsOn; }
}
