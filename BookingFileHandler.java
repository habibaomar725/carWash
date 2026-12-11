package carwash.booking;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

/** Reads and writes bookings in a simple text file. */
public class BookingFileHandler {
    private final Path filePath;

    public BookingFileHandler(String fileName) throws IOException {
        this.filePath = Paths.get(fileName);
        Path parent = filePath.getParent();
        if (parent != null) Files.createDirectories(parent);
        if (!Files.exists(filePath)) Files.createFile(filePath);
    }

    public List<Booking> loadBookings() throws IOException {
        List<Booking> bookings = new ArrayList<Booking>();
        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;
                try {
                    bookings.add(decodeBooking(line));
                } catch (RuntimeException ex) {
                    System.err.println("Skipping invalid booking record at line " + lineNumber + ": " + ex.getMessage());
                }
            }
        }
        return bookings;
    }

    public void saveBookings(List<Booking> bookings) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8)) {
            for (Booking booking : bookings) {
                writer.write(encodeBooking(booking));
                writer.newLine();
            }
        }
    }

    private String encodeBooking(Booking b) {
        StringBuilder itemData = new StringBuilder();
        for (BookingItem item : b.getItems()) {
            if (itemData.length() > 0) itemData.append(';');
            itemData.append(item.getServiceId()).append('~')
                    .append(encodeText(item.getServiceName())).append('~')
                    .append(item.getPrice()).append('~')
                    .append(item.getDurationMinutes());
        }
        return b.getBookingId() + "|" + b.getCustomerId() + "|" + encodeText(b.getVehiclePlate()) + "|"
                + b.getEmployeeId() + "|" + b.getAppointment().toString() + "|" + b.getStatus().name() + "|" + itemData;
    }

    private Booking decodeBooking(String line) {
        String[] fields = line.split("\\|", -1);
        if (fields.length != 7) throw new IllegalArgumentException("Expected 7 fields.");
        List<BookingItem> items = new ArrayList<BookingItem>();
        if (!fields[6].isEmpty()) {
            String[] records = fields[6].split(";", -1);
            for (String record : records) {
                String[] parts = record.split("~", -1);
                if (parts.length != 4) throw new IllegalArgumentException("Invalid service item.");
                items.add(new BookingItem(Integer.parseInt(parts[0]), decodeText(parts[1]),
                        Double.parseDouble(parts[2]), Integer.parseInt(parts[3])));
            }
        }
        return new Booking(Integer.parseInt(fields[0]), Integer.parseInt(fields[1]), decodeText(fields[2]),
                Integer.parseInt(fields[3]), items, java.time.LocalDateTime.parse(fields[4]),
                BookingStatus.valueOf(fields[5]));
    }

    private String encodeText(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private String decodeText(String value) {
        return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
    }
}
