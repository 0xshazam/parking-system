package com.example.parking.model;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

public class RevenueDetail {
    private final SimpleStringProperty label;       // Date or Vehicle Type
    private final SimpleDoubleProperty totalRevenue;
    private final SimpleDoubleProperty standard;
    private final SimpleDoubleProperty vip;
    private final SimpleDoubleProperty occupancy;
    private final SimpleDoubleProperty performance;

    public RevenueDetail(String label, double totalRevenue, double standard, double vip, double occupancy, double performance) {
        this.label = new SimpleStringProperty(label);
        this.totalRevenue = new SimpleDoubleProperty(totalRevenue);
        this.standard = new SimpleDoubleProperty(standard);
        this.vip = new SimpleDoubleProperty(vip);
        this.occupancy = new SimpleDoubleProperty(occupancy);
        this.performance = new SimpleDoubleProperty(performance);
    }

    public String getLabel() { return label.get(); }
    public double getTotalRevenue() { return totalRevenue.get(); }
    public double getStandard() { return standard.get(); }
    public double getVip() { return vip.get(); }
    public double getOccupancy() { return occupancy.get(); }
    public double getPerformance() { return performance.get(); }
}

