package com.cinema.dao;

import com.cinema.connection.DBConnection;
import com.cinema.model.Seat;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeatDAO {

    public List<Seat> getSeatsByShow(int showId) {
        List<Seat> seats = new ArrayList<>();
        String query = "SELECT * FROM seats WHERE show_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, showId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Seat seat = new Seat(
                        rs.getInt("id"),
                        rs.getInt("show_id"),
                        rs.getString("seat_label"),
                        rs.getBoolean("is_booked")
                );
                seats.add(seat);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return seats;
    }
}
