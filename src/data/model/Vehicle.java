package data.model;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class Vehicle {
    private String name;
    private String model;
    private String colour;
    private String chassisNumber;
    private Year year;
    private Owner owner;
    private List<Ticket> tickets = new ArrayList<Ticket>();
    private int count;


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public String getColour() {
        return colour;
    }
    public void setColour(String colour) {
        this.colour = colour;
    }
    public String getChassisNumber() {
        return chassisNumber;
    }
    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }
    public Year getYear() {
        return year;
    }
    public void setYear(Year year) {
        this.year = year;
    }
    public Owner getOwner() {
        return owner;
    }
    public void setOwner(Owner owner) {
        this.owner = owner;
    }
    public List<Ticket> getTickets() {
        return tickets;
    }
    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }



}
