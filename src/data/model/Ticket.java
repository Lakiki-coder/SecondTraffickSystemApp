package data.model;

import java.time.LocalDateTime;

public class Ticket {
    private long ticketId;
    private Vehicle vehicle;
    private Offence offence;
    private boolean hasPaid;
    private Officer officer;
    private LocalDateTime issueDate;
    private LocalDateTime dateOfPayment;

    public long getTicketId() {
        return ticketId;
    }
    public void setTicketId(long ticketId) {
        this.ticketId = ticketId;
    }
    public Vehicle getVehicle() {
        return vehicle;
    }
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    public Offence getOffence() {
        return offence;
    }
    public void setOffence(Offence offence) {
        this.offence = offence;
    }
    public boolean isHasPaid() {
        return hasPaid;
    }
    public void setHasPaid(boolean hasPaid) {
        this.hasPaid = hasPaid;
    }
    public Officer getOfficer() {
        return officer;
    }
    public void setOfficer(Officer officer) {
        this.officer = officer;
    }
    public LocalDateTime getIssueDate() {
        return issueDate;
    }
    public void setIssueDate(LocalDateTime issueDate) {
        this.issueDate = issueDate;
    }
    public LocalDateTime getDateOfPayment() {
        return dateOfPayment;
    }
    public void setDateOfPayment(LocalDateTime dateOfPayment) {
        this.dateOfPayment = dateOfPayment;
    }
    @Override
    public String toString(){
        return "Ticket{" + "id=" + ticketId +  ", vehicle=" + vehicle + ", offence=" + offence;
    }
}

