public class RegularMember extends GymMember {

    private String plan;
    private double price;
    private String referralSource;
    private boolean isEligibleForUpgrade;
    private String removalReason;

    public RegularMember(int id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.plan = "Basic";
        this.price = 6500;
        this.referralSource = referralSource;
        this.isEligibleForUpgrade = true;
        this.removalReason = "";
    }

    // Getters
    public String getPlan() {
        return plan;
    }

    public double getPrice() {
        return price;
    }

    public String getReferralSource() {
        return referralSource;
    }

    public boolean getIsEligibleForUpgrade() {
        return isEligibleForUpgrade;
    }

    public String getRemovalReason() {
        return removalReason;
    }

    // Setters
    public void setPlan(String plan) {
        this.plan = plan;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setReferralSource(String referralSource) {
        this.referralSource = referralSource;
    }

    public void setIsEligibleForUpgrade(boolean isEligibleForUpgrade) {
        this.isEligibleForUpgrade = isEligibleForUpgrade;
    }

    public void setRemovalReason(String removalReason) {
        this.removalReason = removalReason;
    }

    // Methods
    public String upgradePlan(String newPlan) {
        if (!isEligibleForUpgrade) {
            return "Member is not eligible for upgrade!";
        }

        String currentPlan = this.plan;

        switch (newPlan) {
            case "Basic":
                this.price = 6500;
                break;
            case "Standard":
                this.price = 8500;
                break;
            case "Deluxe":
                this.price = 12000;
                break;
            default:
                return "Invalid plan!";
        }

        this.plan = newPlan;
        return "Plan upgraded from " + currentPlan + " to " + newPlan + ". New price: " + this.price;
    }

    public void revertRegularMember(String reason) {
        this.removalReason = reason;
        this.setActiveStatus(false);
        this.isEligibleForUpgrade = false;
    }

    @Override
    public void display() {
        System.out.println("Regular Member:");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Location: " + getLocation());
        System.out.println("Phone: " + getPhone());
        System.out.println("Email: " + getEmail());
        System.out.println("Gender: " + getGender());
        System.out.println("DOB: " + getDOB());
        System.out.println("Membership Start: " + getMembershipStartDate());
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        System.out.println("Attendance: " + getAttendance());
        System.out.println("Loyalty Points: " + getLoyaltyPoints());
        System.out.println("Active: " + getActiveStatus());
        System.out.println("Referral: " + referralSource);
        System.out.println("Eligible for Upgrade: " + isEligibleForUpgrade);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}
