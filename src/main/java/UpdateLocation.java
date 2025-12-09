import java.util.ArrayList;

public class UpdateLocation {
    public static void UpdateLocation(ArrayList<Bay> bays, ArrayList<Service> services) {

        HospitalInformation.waitAnHour();
        MedicalNotification notification = HospitalInformation.getMedicalNotificationFromDoctor();
        String bayName = notification.getBay();
        String serviceName = notification.getService();

        for (Bay bay : bays) {
            for (Service service : bay.getServices()) {
                if (serviceName.equals(service.getName()) || service.isAvailable()) {
                    service.deployStartTime();
                    HospitalInformation.requestPorter(bayName, serviceName);
                    bay.removeService(service);
                    service.setLocation(bayName);
                }
            }
        }

        for (Service service : services) {
            for (Bay bay : bays) {
                if (service.getLocation().equals(bay.getName())) {
                    bay.addServices(service);
                }
            }
        }
    }
}
