package com.cinema.model;

public class Booking {
    private int id;
    private int showId;
    private int seatId;
    private String name;
    private String phone;

    public Booking(int id, int showId, int seatId, String name, String phone) {
        this.id = id;
        this.showId = showId;
        this.seatId = seatId;
        this.name = name;
        this.phone = phone;
    }

    public int getId() { return id; }
    public int getShowId() { return showId; }
    public int getSeatId() { return seatId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
}
