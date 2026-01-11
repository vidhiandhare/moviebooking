package com.cinema.model;

public class Show {
    private int id;
    private int movieId;
    private String hall;
    private String time;

    // Constructor with all fields
    public Show(int id, int movieId, String hall, String time) {
        this.id = id;
        this.movieId = movieId;
        this.hall = hall;
        this.time = time;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getHall() {
        return hall;
    }

    public String getTime() {
        return time;
    }
}
