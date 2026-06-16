public class PremiumMember extends GymMember {
    private final double premiumCharge = 50000;
    private String personalTrainer;
    public boolean isFullPayment;
    public double paidAmount, discountAmount;

    public PremiumMember(int id, String name, String location, String phone, String email, 
                         String gender, String DOB, String membershipStartDate, 
                         String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }
    @Override
    public void markAttendance() {
        if (this.activeStatus) {
            this.attendance++;
            this.loyaltyPoints += 10;  // Premium members earn 10 loyalty points per visit
        } else {
            System.out.println("Cannot mark attendance. Membership is inactive.");
        }
    }
    public String payDueAmount(double amount) {
        if (isFullPayment) return "Payment already completed.";
        if ((paidAmount + amount) > premiumCharge) return "Exceeds required amount.";
        
        paidAmount += amount;
        if (paidAmount == premiumCharge) isFullPayment = true;
        
        return "Paid: " + paidAmount + ", Remaining: " + (premiumCharge - paidAmount);
    }
    public String calculateDiscount() {
        if (isFullPayment) {
            discountAmount = premiumCharge * 0.10;
            return "Discount Applied: " + discountAmount;
        }
        return "No discount applied.";
    }
    public void revertPremiumMember() {
        resetMember();
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Trainer: " + personalTrainer + ", Paid: " + paidAmount + ", Full Payment: " + isFullPayment + ", Remaining: " + (premiumCharge - paidAmount));
        if (isFullPayment) System.out.println("Discount: " + discountAmount);
    }
}