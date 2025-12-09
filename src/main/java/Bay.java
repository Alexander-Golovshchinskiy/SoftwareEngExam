import java.util.ArrayList;

public class Bay {

    private ArrayList<Service> servicesDeployed;
    private String name;

    public Bay(String name, ArrayList<Service> servicesDeployed) {
        this.servicesDeployed = servicesDeployed;
        this.name = name;
    }

    public ArrayList<Service> getServices() {
        return servicesDeployed;
    }
    public String getName() {
        return name;
    }

    public void removeService(Service service) {
        this.servicesDeployed.remove(service);
    }

    public void addServices(Service service) {
        servicesDeployed.add(service);
    }

    public String displayBay(){
            StringBuilder sb = new StringBuilder();
            sb.append("<html>Name: ").append(name).append("<br>");
            for(Service s: servicesDeployed){
                sb.append(s.displayService(s.getName())).append("<br>");
            }
            return sb.toString();
    }

}
