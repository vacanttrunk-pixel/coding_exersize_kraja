package com.smartoffice.config;

public class OfficeConfig {
    private static OfficeConfig instance;
    private int occupancyThreshold = 2; // default

    private OfficeConfig() {}

    public static OfficeConfig getInstance() {
        if (instance == null) {
            instance = new OfficeConfig();
        }
        return instance;
    }

    public int getOccupancyThreshold() {
        return occupancyThreshold;
    }

    public void setOccupancyThreshold(int threshold) {
        this.occupancyThreshold = threshold;
    }
}
