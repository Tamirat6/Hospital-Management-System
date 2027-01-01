public class Nurse {

    private Integer nurseId;
    private String name;
    private String shift;

    // Default Constructor
    public Nurse() {
    }

    // Parameterized Constructor
    public Nurse(Integer nurseId, String name, String shift) {
        this.nurseId = nurseId;
        this.name = name;
        this.shift = shift;
    }

    // Getters
    public Integer getNurseId() {
        return nurseId;
    }

    public String getName() {
        return name;
    }

    public String getShift() {
        return shift;
    }

    // Setters
    public void setNurseId(Integer nurseId) {
        this.nurseId = nurseId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    // Assign Nurse
    public void assignNurse() {
        System.out.println("Nurse assigned successfully.");
    }

    // View Nurse Information
    public void viewNurse() {
        System.out.println("Nurse Name: " + name);
    }
}