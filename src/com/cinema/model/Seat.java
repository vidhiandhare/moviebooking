package com.cinema.model;

public class Seat {
    private int id;
    private int showId;
    private String seatLabel;
    private boolean isBooked;

    public Seat(int id, int showId, String seatLabel, boolean isBooked) {
        this.id = id;
        this.showId = showId;
        this.seatLabel = seatLabel;
        this.isBooked = isBooked;
    }

    public int getId() {
        return id;
    }

    public int getShowId() {
        return showId;
    }

    public String getSeatLabel() {
        return seatLabel;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    @Override
    public String toString() {
        return seatLabel + (isBooked ? " (Booked)" : "");
    }
}
