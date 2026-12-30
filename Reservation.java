import java.io.Serializable;
import java.util.*;
public class Reservation implements Serializable {
    private int id,showtimeid;
    private String customerName;
    private ArrayList<String> seats;
    private double totalprice;
    public Reservation(int id, int showtimeid, String customerName, ArrayList<String> seats, double totalprice) {
        this.id = id;
        this.showtimeid = showtimeid;
        this.customerName = customerName;
        this.seats = seats;
        this.totalprice = totalprice;
    }
    public int getId() {
        return id;
    }
    public int getShowtimeid() {
        return showtimeid;
    }
    public String getCustomerName() {
        return customerName;
    }
    public ArrayList<String> getSeats() {
        return seats;
    }
    public double getTotalprice() {
        return totalprice;
    }
    @Override
    public String toString() {
        return "Reservation [id=" + id + ", showtimeid=" + showtimeid + ", customerName=" + customerName + ", seats="
                + seats + ", totalprice=" + totalprice + ", getId()=" + getId() + ", getShowtimeid()=" + getShowtimeid()
                + ", getCustomerName()=" + getCustomerName() + ", getSeats()=" + getSeats() + ", getTotalprice()="
                + getTotalprice() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
                + super.toString() + "]";
    }
    
}
