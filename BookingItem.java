package carwash.booking;

/** One service saved as part of a booking. The price is a snapshot at booking time. */
public class BookingItem {
    private int serviceId;
    private String serviceName;
    private double price;
    private int durationMinutes;

    public BookingItem(int serviceId, String serviceName, double price, int durationMinutes) {
        setServiceId(serviceId);
        setServiceName(serviceName);
        setPrice(price);
        setDurationMinutes(durationMinutes);
    }

    public int getServiceId() { return serviceId; }
    public void setServiceId(int serviceId) {
        if (serviceId <= 0) throw new IllegalArgumentException("Service ID must be positive.");
        this.serviceId = serviceId;
    }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) {
        if (serviceName == null || serviceName.trim().isEmpty()) {
            throw new IllegalArgumentException("Service name is required.");
        }
        this.serviceName = serviceName.trim();
    }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative.");
        this.price = price;
    }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes < 0) throw new IllegalArgumentException("Duration cannot be negative.");
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String toString() {
        return serviceName + " - " + String.format("%.2f", price) + " EGP (" + durationMinutes + " min)";
    }
}
