package carwash.booking;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Business operations for creating, finding, updating and deleting bookings. */
public class BookingManager {
    private final List<Booking> bookings;
    private final BookingFileHandler fileHandler;
    private int nextBookingId;

    public BookingManager(String fileName) throws IOException {
        fileHandler = new BookingFileHandler(fileName);
        bookings = new ArrayList<Booking>(fileHandler.loadBookings());
        nextBookingId = 1;
        for (Booking booking : bookings) {
            if (booking.getBookingId() >= nextBookingId) nextBookingId = booking.getBookingId() + 1;
        }
    }

    public Booking createBooking(int customerId, String vehiclePlate, int employeeId,
                                 List<BookingItem> items, java.time.LocalDateTime appointment) throws IOException {
        Booking booking = new Booking(nextBookingId++, customerId, vehiclePlate, employeeId,
                items, appointment, BookingStatus.WAITING);
        bookings.add(booking);
        save();
        return booking;
    }

    public void updateBooking(Booking updatedBooking) throws IOException {
        int index = findIndex(updatedBooking.getBookingId());
        if (index == -1) throw new IllegalArgumentException("Booking was not found.");
        bookings.set(index, updatedBooking);
        save();
    }

    public void updateStatus(int bookingId, BookingStatus newStatus) throws IOException {
        Booking booking = findBooking(bookingId);
        if (booking == null) throw new IllegalArgumentException("Booking was not found.");
        if (booking.getStatus() == BookingStatus.CANCELLED && newStatus != BookingStatus.CANCELLED) {
            throw new IllegalArgumentException("A cancelled booking cannot be reopened in this version.");
        }
        booking.setStatus(newStatus);
        save();
    }

    public void deleteBooking(int bookingId) throws IOException {
        int index = findIndex(bookingId);
        if (index == -1) throw new IllegalArgumentException("Booking was not found.");
        bookings.remove(index);
        save();
    }

    public Booking findBooking(int bookingId) {
        int index = findIndex(bookingId);
        return index == -1 ? null : bookings.get(index);
    }

    public List<Booking> getAllBookings() {
        return Collections.unmodifiableList(bookings);
    }

    private int findIndex(int bookingId) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId() == bookingId) return i;
        }
        return -1;
    }

    private void save() throws IOException {
        fileHandler.saveBookings(bookings);
    }
}
