//subclass of GymMember
public class RegularMember extends GymMember{
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    //Constructor
    public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String referralSource){
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.attendanceLimit = 30;
        this.isEligibleForUpgrade = false;
        this.removalReason = "";
        this.referralSource = referralSource;
        this.plan = "basic";
        this.price = 6500;
    }
    //Accessor method(Getter)
    public int getAttendanceLimit(){
        return attendanceLimit;
    }
    public boolean getIsEligibleForUpgrade(){
        return isEligibleForUpgrade;
    }
    public String getRemovalReason(){
        return removalReason;
    }
    public String getReferralSource(){
        return referralSource;
    }
    public String getPlan(){
        return plan;
    }
    public double getPrice(){
        return price;
    }
    // Implementing markAttendance() from GymMember class
    @Override
    public void markAttendance(){
        if (activeStatus){
            attendance++;
            loyaltyPoints += 5;
            if (attendance >= attendanceLimit){// Corrected to >=
                isEligibleForUpgrade = true;
            }
            System.out.println("Attendance marked successfully. Total Attendance: " + attendance);
        }else{
            System.out.println("Membership is not active. Activate membership first.");
        }
    }
    // Method to get plan price
    public double getPlanPrice(String plan){
        switch (plan.toLowerCase()){
            case "basic":
                return 6500;
                case "standard":
                    return 12500;
                    case "deluxe":
                        return 18500;
                        default:
                            return -1; // Invalid plan
        }
    }
    // Method to upgrade plan
    public String upgradePlan(String newPlan){
        if (!activeStatus){
            return "Membership is not active. Activate membership first.";
        }
        if (!isEligibleForUpgrade){
            return "You are not eligible for an upgrade yet. Reach the attendance limit first.";
        }
        if (newPlan.equalsIgnoreCase(plan)){
            return "You are already subscribed to the " + plan + " plan.";
        }
        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1){
            return "Invalid plan selected.";
        }
        plan = newPlan;
        price = newPrice;
        return "Plan upgraded to " + newPlan + " successfully.";
    }
    // Method to revert a RegularMember
    public void revertRegularMember(String removalReason){
        resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
        System.out.println("Regular member reverted. Removal reason: " + removalReason);
    }
    // Overriding display method
    @Override
    public void display(){
        super.display();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()){
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}