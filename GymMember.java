import java.util.ArrayList;

public abstract class GymMember {

    private int id;
    private String name;
    private String location;
    private String phone;
    private String email;
    private String gender;
    private String dob;
    private String membershipStartDate;
    private boolean activeStatus;
    private int attendance;
    private double loyaltyPoints;

    public GymMember(int id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.dob = dob;
        this.membershipStartDate = membershipStartDate;
        this.activeStatus = true;
        this.attendance = 0;
        this.loyaltyPoints = 0;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getGender() {
        return gender;
    }

    public String getDOB() {
        return dob;
    }

    public String getMembershipStartDate() {
        return membershipStartDate;
    }

    public boolean getActiveStatus() {
        return activeStatus;
    }

    public int getAttendance() {
        return attendance;
    }

    public double getLoyaltyPoints() {
        return loyaltyPoints;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDOB(String dob) {
        this.dob = dob;
    }

    public void setMembershipStartDate(String membershipStartDate) {
        this.membershipStartDate = membershipStartDate;
    }

    public void setActiveStatus(boolean activeStatus) {
        this.activeStatus = activeStatus;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    public void setLoyaltyPoints(double loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    // Methods
    public void activateMembership() {
        this.activeStatus = true;
    }

    public void deactivateMembership() {
        this.activeStatus = false;
    }

    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5;
    }

    public abstract void display();
}
