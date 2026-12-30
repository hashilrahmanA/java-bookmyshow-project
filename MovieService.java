import java.util.ArrayList;
import java.util.logging.FileHandler;
public class MovieService {
    private Datafile data;
    private int nextMovieId;
    private int nextShowtimeId;
    private int nextReservationId;
    public MovieService() {
        data = FileHander.loadData();
        nextMovieId = getNextMovieId();
        nextShowtimeId = getNextShowtimeId();
        nextReservationId = getNextReservationId();
    }
    private int getNextMovieId() {
        int largestId = 0;
        for (Movie movie : data.getMovies()) {
            if (movie.getId() > largestId) largestId = movie.getId();
        }
        return largestId + 1;
    }
    private int getNextShowtimeId() {
        int largestId = 0;
        for (Showtime show : data.getShowtimes()) {
            if (show.getId() > largestId) largestId = show.getId();
        }
        return largestId + 1;
    }
    private int getNextReservationId() {
        int largestId = 0;
        for (Reservation reservation : data.getReservations()) {
            if (reservation.getId() > largestId) largestId = reservation.getId();
        }
        return largestId + 1;
    }
    private Movie findMovie(int id) {
        for (Movie movie : data.getMovies()) {
            if (movie.getId() == id) return movie;
        }
        return null;
    }
    private Showtime findShowtime(int id) {
        for (Showtime show : data.getShowtimes()) {
            if (show.getId() == id) return show;
        }
        return null;
    }
    private void save() {
        FileHander.saveData(data);
    }
    public void listMovies() {
        if (data.getMovies().isEmpty()) {
            System.out.println("No movies found.");
            return;
        }
        for (Movie movie : data.getMovies()) System.out.println(movie);
    }
    public void addMovie(String title, String genre, int duration) {
        data.getMovies().add(new Movie(nextMovieId++, title, genre, duration));
        save();
        System.out.println("Movie added.");
    }
    public void updateMovie(int id, String title, String genre, int duration) {
        Movie movie = findMovie(id);
        if (movie == null) {
            System.out.println("Movie not found.");
            return;
        }
        movie.setTitle(title);
        movie.setGenre(genre);
        movie.setDuration(duration);
        save();
        System.out.println("Movie updated.");
    }
    public void deleteMovie(int id) {
        Movie movie = findMovie(id);
        if (movie == null) {
            System.out.println("Movie not found.");
            return;
        }
        for (Showtime show : data.getShowtimes()) {
            if (show.getMovieid() == id) {
                System.out.println("Delete this movie's showtimes first.");
                return;
            }
        }
        data.getMovies().remove(movie);
        save();
        System.out.println("Movie deleted.");
    }
    public void listShowtimes() {
        if (data.getShowtimes().isEmpty()) {
            System.out.println("No showtimes found.");
            return;
        }
        for (Showtime show : data.getShowtimes()) {
            Movie movie = findMovie(show.getMovieid());
            String title = movie == null ? "Unknown movie" : movie.getTitle();
            System.out.println(show.getId() + " | " + title + " | " + show.getDate()
                    + " " + show.getTime() + " | ₹" + show.getPrice()
                    + " | Seats available: " + show.getAvailableSeats());
        }
    }
    public void addShowtime(int movieId, String date, String time, double price) {
        if (findMovie(movieId) == null) {
            System.out.println("Movie not found.");
            return;
        }
        data.getShowtimes().add(new Showtime(nextShowtimeId++, movieId, date, time, price,new ArrayList<>()));
        save();
        System.out.println("Showtime added.");
    }
    public void reserveSeats(int showtimeId, String customer, ArrayList<String> seats) {
        Showtime show = findShowtime(showtimeId);
        if (show == null) {
            System.out.println("Showtime not found.");
            return;
        }
        if (seats.isEmpty()) {
            System.out.println("Enter at least one seat.");
            return;
        }
        ArrayList<String> checkedSeats = new ArrayList<>();
        for (String seat : seats) {
            seat = seat.toUpperCase();
            if (!seat.matches("[A-E][1-6]") || checkedSeats.contains(seat)
                    || show.isSeatBooked(seat)) {
                System.out.println("Seat is invalid or already booked: " + seat);
                return;
            }
            checkedSeats.add(seat);
        }
        for (String seat : checkedSeats) show.bookSeat(seat);
        double total = checkedSeats.size() * show.getPrice();
        data.getReservations().add(new Reservation(nextReservationId++, showtimeId,
                customer, checkedSeats, total));
        save();
        System.out.println("Reservation confirmed.");
    }
    public void listReservations() {
        if (data.getReservations().isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        for (Reservation reservation : data.getReservations()) System.out.println(reservation);
    }
    public void cancelReservation(int id) {
        Reservation reservation = null;
        for (Reservation item : data.getReservations()) {
            if (item.getId() == id) reservation = item;
        }
        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }
        Showtime show = findShowtime(reservation.getShowtimeid());
        if (show != null) show.releaseSeats(reservation.getSeats());
        data.getReservations().remove(reservation);
        save();
        System.out.println("Reservation cancelled.");
    }
}
