package com.cinema.gui;

import com.cinema.dao.MovieDAO;
import com.cinema.dao.ShowDAO;
import com.cinema.dao.SeatDAO;
import com.cinema.dao.BookingDAO;
import com.cinema.model.Movie;
import com.cinema.model.Show;
import com.cinema.model.Seat;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class CinemaGUI extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel moviePanel, showPanel, seatPanel, bookingPanel;

    private MovieDAO movieDAO;
    private ShowDAO showDAO;
    private SeatDAO seatDAO;
    private BookingDAO bookingDAO;

    private Movie selectedMovie;
    private Show selectedShow;
    private Seat selectedSeat;

    private JTextField searchField;

    public CinemaGUI() {
        movieDAO = new MovieDAO();
        showDAO = new ShowDAO();
        seatDAO = new SeatDAO();
        bookingDAO = new BookingDAO();

        setTitle("Cinema Booking System");
        setSize(750, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        createMoviePanel();
        createShowPanel();
        createSeatPanel();
        createBookingPanel();

        add(mainPanel);
        setVisible(true);
    }

    // ----------------- MOVIE PANEL -----------------
    private void createMoviePanel() {
        moviePanel = new JPanel(new BorderLayout(10, 10));
        moviePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("🎬 Select a Movie");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        moviePanel.add(titleLabel, BorderLayout.NORTH);

        // Search Bar (Top)
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JLabel searchLabel = new JLabel("Search Movie:");
        searchLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        moviePanel.add(searchPanel, BorderLayout.NORTH);

        // Movie List (Center)
        JPanel movieListPanel = new JPanel();
        movieListPanel.setLayout(new BoxLayout(movieListPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(movieListPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        moviePanel.add(scrollPane, BorderLayout.CENTER);

        // Load All Movies Initially
        loadMovies(movieListPanel, movieDAO.getAllMovies());

        // Search Button Action
        searchButton.addActionListener(e -> {
            String query = searchField.getText().trim().toLowerCase();
            List<Movie> allMovies = movieDAO.getAllMovies();
            List<Movie> filtered = allMovies.stream()
                    .filter(m -> m.getTitle().toLowerCase().contains(query))
                    .collect(Collectors.toList());
            movieListPanel.removeAll();
            loadMovies(movieListPanel, filtered);
            movieListPanel.revalidate();
            movieListPanel.repaint();
        });

        mainPanel.add(moviePanel, "moviePanel");
    }

    private void loadMovies(JPanel movieListPanel, List<Movie> movies) {
        ButtonGroup group = new ButtonGroup();

        if (movies.isEmpty()) {
            JLabel noMovieLabel = new JLabel("No movies found.");
            noMovieLabel.setFont(new Font("Arial", Font.ITALIC, 16));
            noMovieLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            movieListPanel.add(noMovieLabel);
            return;
        }

        for (Movie movie : movies) {
            JRadioButton button = new JRadioButton(movie.getTitle());
            button.setFont(new Font("Arial", Font.PLAIN, 18));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.addActionListener(e -> {
                selectedMovie = movie;
                loadShows();
                cardLayout.show(mainPanel, "showPanel");
            });
            group.add(button);
            movieListPanel.add(Box.createVerticalStrut(10));
            movieListPanel.add(button);
        }
    }

    // ----------------- SHOW PANEL -----------------
    private void createShowPanel() {
        showPanel = new JPanel();
        showPanel.setLayout(new BoxLayout(showPanel, BoxLayout.Y_AXIS));
        showPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.add(showPanel, "showPanel");
    }

    private void loadShows() {
        showPanel.removeAll();

        JButton backButton = new JButton("⬅ Back to Movies");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "moviePanel"));
        showPanel.add(backButton);

        JLabel label = new JLabel("Select Show for: " + selectedMovie.getTitle());
        label.setFont(new Font("Arial", Font.BOLD, 20));
        showPanel.add(Box.createVerticalStrut(10));
        showPanel.add(label);

        List<Show> shows = showDAO.getShowsByMovie(selectedMovie.getId());
        ButtonGroup group = new ButtonGroup();

        if (shows.isEmpty()) {
            JLabel noShowLabel = new JLabel("No shows available for this movie.");
            noShowLabel.setFont(new Font("Arial", Font.ITALIC, 16));
            showPanel.add(Box.createVerticalStrut(10));
            showPanel.add(noShowLabel);
        } else {
            for (Show show : shows) {
                JRadioButton button = new JRadioButton(show.getHall() + " - " + show.getTime());
                button.setFont(new Font("Arial", Font.PLAIN, 16));
                button.addActionListener(e -> {
                    selectedShow = show;
                    loadSeats();
                    cardLayout.show(mainPanel, "seatPanel");
                });
                group.add(button);
                showPanel.add(Box.createVerticalStrut(10));
                showPanel.add(button);
            }
        }

        showPanel.revalidate();
        showPanel.repaint();
    }

    // ----------------- SEAT PANEL -----------------
    private void createSeatPanel() {
        seatPanel = new JPanel();
        seatPanel.setLayout(new BoxLayout(seatPanel, BoxLayout.Y_AXIS));
        seatPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.add(seatPanel, "seatPanel");
    }

    private void loadSeats() {
        seatPanel.removeAll();

        JButton backButton = new JButton("⬅ Back to Shows");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "showPanel"));
        seatPanel.add(backButton);

        JLabel label = new JLabel("Select Seat for: " + selectedShow.getHall() + " at " + selectedShow.getTime());
        label.setFont(new Font("Arial", Font.BOLD, 20));
        seatPanel.add(Box.createVerticalStrut(10));
        seatPanel.add(label);

        List<Seat> seats = seatDAO.getSeatsByShow(selectedShow.getId());
        ButtonGroup group = new ButtonGroup();

        for (Seat seat : seats) {
            JRadioButton button = new JRadioButton(seat.getSeatLabel() + (seat.isBooked() ? " (Booked)" : ""));
            button.setFont(new Font("Arial", Font.PLAIN, 16));
            button.setEnabled(!seat.isBooked());
            button.addActionListener(e -> {
                selectedSeat = seat;
                cardLayout.show(mainPanel, "bookingPanel");
            });
            group.add(button);
            seatPanel.add(Box.createVerticalStrut(8));
            seatPanel.add(button);
        }

        seatPanel.revalidate();
        seatPanel.repaint();
    }

    // ----------------- BOOKING PANEL -----------------
    private void createBookingPanel() {
        bookingPanel = new JPanel();
        bookingPanel.setLayout(new BoxLayout(bookingPanel, BoxLayout.Y_AXIS));
        bookingPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton backButton = new JButton("⬅ Back to Seats");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "seatPanel"));
        bookingPanel.add(backButton);

        JLabel nameLabel = new JLabel("Enter Name:");
        JTextField nameField = new JTextField(20);
        JLabel phoneLabel = new JLabel("Enter Phone:");
        JTextField phoneField = new JTextField(20);
        JButton confirmButton = new JButton("Confirm Booking");

        nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        phoneLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        confirmButton.setFont(new Font("Arial", Font.BOLD, 16));

        bookingPanel.add(Box.createVerticalStrut(10));
        bookingPanel.add(nameLabel);
        bookingPanel.add(nameField);
        bookingPanel.add(Box.createVerticalStrut(10));
        bookingPanel.add(phoneLabel);
        bookingPanel.add(phoneField);
        bookingPanel.add(Box.createVerticalStrut(20));
        bookingPanel.add(confirmButton);

        confirmButton.addActionListener(e -> {
            String name = nameField.getText();
            String phone = phoneField.getText();
            if (!name.isEmpty() && !phone.isEmpty()) {
                bookingDAO.bookSeat(selectedShow.getId(), selectedSeat.getId(), name, phone);
                JOptionPane.showMessageDialog(this, "Booking Confirmed!");
                loadSeats();
                cardLayout.show(mainPanel, "seatPanel");
            } else {
                JOptionPane.showMessageDialog(this, "Please enter Name and Phone.");
            }
        });

        mainPanel.add(bookingPanel, "bookingPanel");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CinemaGUI::new);
    }
}
