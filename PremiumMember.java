public class PremiumMember extends GymMember {

    private double premiumCharge;
    private double paidAmount;
    private boolean isFullPayment;
    private double discountAmount;
    private String personalTrainer;

    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.premiumCharge = 50000;
        this.paidAmount = 0;
        this.isFullPayment = false;
        this.discountAmount = 0;
        this.personalTrainer = personalTrainer;
    }

    // Getters
    public double getPremiumCharge() {
        return premiumCharge;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public boolean getIsFullPayment() {
        return isFullPayment;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public String getPersonalTrainer() {
        return personalTrainer;
    }

    // Setters
    public void setPremiumCharge(double premiumCharge) {
        this.premiumCharge = premiumCharge;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public void setIsFullPayment(boolean isFullPayment) {
        this.isFullPayment = isFullPayment;
    }

    public void setDiscountAmount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public void setPersonalTrainer(String personalTrainer) {
        this.personalTrainer = personalTrainer;
    }

    // Methods
    public void calculateDiscount() {
        if (getAttendance() > 20) {
            this.discountAmount = premiumCharge * 0.10; // 10% discount
        } else if (getAttendance() > 10) {
            this.discountAmount = premiumCharge * 0.05; // 5% discount
        } else {
            this.discountAmount = 0;
        }
    }

    public String payDueAmount(double amount) {
        this.paidAmount += amount;
        double netAmount = premiumCharge - discountAmount;

        if (this.paidAmount >= netAmount) {
            this.isFullPayment = true;
            double change = this.paidAmount - netAmount;
            if (change > 0) {
                return "Payment successful! Full payment completed. Change: " + change;
            }
            return "Payment successful! Full payment completed.";
        } else {
            double remaining = netAmount - this.paidAmount;
            return "Payment successful! Remaining amount: " + remaining;
        }
    }

    public void revertPremiumMember() {
        this.setActiveStatus(false);
        this.paidAmount = 0;
        this.isFullPayment = false;
        this.discountAmount = 0;
    }

    @Override
    public void display() {
        System.out.println("Premium Member:");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Location: " + getLocation());
        System.out.println("Phone: " + getPhone());
        System.out.println("Email: " + getEmail());
        System.out.println("Gender: " + getGender());
        System.out.println("DOB: " + getDOB());
        System.out.println("Membership Start: " + getMembershipStartDate());
        System.out.println("Premium Charge: " + premiumCharge);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment: " + isFullPayment);
        System.out.println("Discount: " + discountAmount);
        System.out.println("Attendance: " + getAttendance());
        System.out.println("Loyalty Points: " + getLoyaltyPoints());
        System.out.println("Active: " + getActiveStatus());
        System.out.println("Trainer: " + personalTrainer);
    }
}
