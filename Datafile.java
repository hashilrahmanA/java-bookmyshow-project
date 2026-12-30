import java.util.*;
import java.io.Serializable;
public class Datafile implements Serializable{
      private ArrayList<Movie> movies=new ArrayList<>();
      private ArrayList<Showtime> showtimes=new ArrayList<>();
      private ArrayList<Reservation> reservations=new ArrayList<>();
      public ArrayList<Movie> getMovies() {
                return movies;
      }
      public ArrayList<Showtime> getShowtimes() {
                return showtimes;
      }
      public ArrayList<Reservation> getReservations() {
                return reservations;
      }
}
