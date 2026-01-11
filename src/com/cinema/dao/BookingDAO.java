package com.cinema.dao;

import com.cinema.connection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookingDAO {

    public boolean bookSeat(int showId, int seatId, String name, String phone) {
        String query = "INSERT INTO bookings (show_id, seat_id, name, phone) VALUES (?, ?, ?, ?)";
        String updateSeat = "UPDATE seats SET is_booked = 1 WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             PreparedStatement stmt2 = conn.prepareStatement(updateSeat)) {

            conn.setAutoCommit(false);

            stmt.setInt(1, showId);
            stmt.setInt(2, seatId);
            stmt.setString(3, name);
            stmt.setString(4, phone);
            stmt.executeUpdate();

            stmt2.setInt(1, seatId);
            stmt2.executeUpdate();

            conn.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
