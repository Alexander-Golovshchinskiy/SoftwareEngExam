public class Service {

    private String location;
    private int timeLimit;
    private int startTime;
    private int timeWorking;
    private String name;

    public Service(String location, int timeLimit, String name) {
        this.location = location;
        this.timeLimit = timeLimit;
        this.name = name;
    }

    public int getTimeWorking(){
        this.timeWorking = HospitalInformation.getHourCount() - this.startTime;
        return timeWorking;
    }

    public String getName(){
        return name;
    }

    public void deployStartTime(){
        this.startTime = HospitalInformation.getHourCount();
    }
    public boolean isAvailable(){
        if (this.getTimeWorking() > this.timeLimit){
            return false;
        }
        return true;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public String displayService(String name){
        StringBuilder sb = new StringBuilder();
        sb.append(name).append("<br>").append("Available: ").append(this.isAvailable());
        return sb.toString();
    }

}
