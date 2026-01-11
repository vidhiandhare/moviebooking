package com.cinema.dao;

import com.cinema.connection.DBConnection;
import com.cinema.model.Show;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShowDAO {

    public List<Show> getShowsByMovie(int movieId) {
        List<Show> shows = new ArrayList<>();
        String query = "SELECT * FROM shows WHERE movie_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, movieId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Show show = new Show(
                        rs.getInt("id"),
                        rs.getInt("movie_id"),
                        rs.getString("hall"),
                        rs.getString("time")
                );
                shows.add(show);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return shows;
    }
}
