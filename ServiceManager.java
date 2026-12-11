import java.util.ArrayList;

public class ServiceManager {
    private ArrayList<Service> services;

    public ServiceManager() {
        services = new ArrayList<>();

        services.add(new Service("Basic Washing", 100, 30));
        services.add(new Service("Interior Cleaning", 200, 45));
        services.add(new Service("Full Detailing", 500, 90));
    }

    public boolean addService(Service service) {
        if (findService(service.getName()) != null) {
            return false;
        }

        services.add(service);
        return true;
    }

    public boolean updateService(Service oldService, String newName,
                                 double newPrice, int newDuration) {
        Service sameName = findService(newName);

        if (sameName != null && sameName != oldService) {
            return false;
        }

        oldService.setName(newName);
        oldService.setPrice(newPrice);
        oldService.setDuration(newDuration);
        return true;
    }

    public void deleteService(Service service) {
        services.remove(service);
    }

    public Service findService(String name) {
        for (Service service : services) {
            if (service.getName().equalsIgnoreCase(name.trim())) {
                return service;
            }
        }

        return null;
    }

    public ArrayList<Service> searchServices(String keyword) {
        ArrayList<Service> result = new ArrayList<>();

        for (Service service : services) {
            if (service.getName().toLowerCase()
                    .contains(keyword.trim().toLowerCase())) {
                result.add(service);
            }
        }

        return result;
    }

    public ArrayList<Service> getServices() {
        return services;
    }
}
