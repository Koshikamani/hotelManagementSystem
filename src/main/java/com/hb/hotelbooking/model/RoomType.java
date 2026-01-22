package com.hb.hotelbooking.model;

public enum RoomType {

    LUXURY(5000),
    DELUXE(3000),
    NORMAL(1500),
    SECOND_CLASS(800);

    private final double pricePerNight;

    RoomType(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    public double getPricePerNight() {
        return pricePerNight;
    }
}
