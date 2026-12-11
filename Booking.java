package carwash.booking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Represents one customer order/booking, which may contain several services. */
public class Booking {
    private int bookingId;
    private int customerId;
    private String vehiclePlate;
    private int employeeId;
    private ArrayList<BookingItem> items;
    private LocalDateTime appointment;
    private BookingStatus status;

    public Booking(int bookingId, int customerId, String vehiclePlate, int employeeId,
                   List<BookingItem> items, LocalDateTime appointment, BookingStatus status) {
        setBookingId(bookingId);
        setCustomerId(customerId);
        setVehiclePlate(vehiclePlate);
        setEmployeeId(employeeId);
        this.items = new ArrayList<BookingItem>();
        if (items != null) this.items.addAll(items);
        setAppointment(appointment);
        setStatus(status);
        validateHasItems();
    }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) {
        if (bookingId <= 0) throw new IllegalArgumentException("Booking ID must be positive.");
        this.bookingId = bookingId;
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) {
        if (customerId <= 0) throw new IllegalArgumentException("Customer ID must be positive.");
        this.customerId = customerId;
    }

    public String getVehiclePlate() { return vehiclePlate; }
    public void setVehiclePlate(String vehiclePlate) {
        if (vehiclePlate == null || vehiclePlate.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle plate is required.");
        }
        this.vehiclePlate = vehiclePlate.trim();
    }

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) {
        if (employeeId <= 0) throw new IllegalArgumentException("Employee ID must be positive.");
        this.employeeId = employeeId;
    }

    public List<BookingItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void setItems(List<BookingItem> items) {
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("A booking must contain at least one service.");
        this.items = new ArrayList<BookingItem>(items);
    }

    public void addService(BookingItem item) {
        if (item == null) throw new IllegalArgumentException("Service item cannot be null.");
        items.add(item);
    }

    public boolean removeService(int serviceId) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getServiceId() == serviceId) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public LocalDateTime getAppointment() { return appointment; }
    public void setAppointment(LocalDateTime appointment) {
        if (appointment == null) throw new IllegalArgumentException("Appointment is required.");
        this.appointment = appointment;
    }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) {
        if (status == null) throw new IllegalArgumentException("Booking status is required.");
        this.status = status;
    }

    public double calculateTotal() {
        double total = 0;
        for (BookingItem item : items) total += item.getPrice();
        return total;
    }

    public int calculateTotalDuration() {
        int total = 0;
        for (BookingItem item : items) total += item.getDurationMinutes();
        return total;
    }

    private void validateHasItems() {
        if (items.isEmpty()) throw new IllegalArgumentException("A booking must contain at least one service.");
    }
}
