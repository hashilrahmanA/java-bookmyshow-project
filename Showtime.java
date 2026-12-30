import java.io.Serializable;
import java.util.*;
public class Showtime implements Serializable{
    public static final int Total_SEATS=30;
    private int id,movieid;
    private String date,time;
    private double price;
    private ArrayList<String> bookedseats;
    public Showtime(int id, int movieid, String date, String time, double price, ArrayList<String> bookedseats) {
        this.id = id;
        this.movieid = movieid;
        this.date = date;
        this.time = time;
        this.price = price;
        this.bookedseats = bookedseats;
    }
    public int getId() {
        return id;
    }
    public int getMovieid() {
        return movieid;
    }
    public String getDate() {
        return date;
    }
    public String getTime() {
        return time;
    }
    public double getPrice() {
        return price;
    }
    public ArrayList<String> getBookedseats() {
        return bookedseats;
    }
    public boolean isSeatBooked(String seat){
        return bookedseats.contains(seat);
    }
    public void bookSeat(String seat){
        bookedseats.add(seat);
    }
    public void releaseSeats(ArrayList<String> seats){
        bookedseats.removeAll(seats);
    }
    public int getAvailableSeats(){
        return Total_SEATS-bookedseats.size();
    }
}
