class RegularMember extends GymMember {
    private static final int ATTENDANCE_LIMIT = 30;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    private String originalPlan;
    private double originalPrice;

    public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB, 
                         String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate, 0, 0.0, true);
        this.isEligibleForUpgrade = false;
        this.plan = "Basic";
        this.price = 6500;
        this.referralSource = referralSource;
        this.removalReason = "";

        // Store the original plan and price for potential reversion
        this.originalPlan = this.plan;
        this.originalPrice = this.price;
    }

    public void markAttendance() {
        attendance++;
        loyaltyPoints += 5;
        checkUpgradeEligibility();
    }

    private void checkUpgradeEligibility() {
        if (attendance >= ATTENDANCE_LIMIT) {
            isEligibleForUpgrade = true;
        }
    }

    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic": return 6500;
            case "standard": return 12500;
            case "deluxe": return 18500;
            default: return -1;  // Invalid plan
        }
    }

    public String upgradePlan(String newPlan) {
        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1) return "Invalid plan selected";
        if (!isEligibleForUpgrade) return "You don't meet the eligibility criteria for an upgrade";
        if (this.plan.equalsIgnoreCase(newPlan)) return "Already subscribed to this plan";

        this.plan = newPlan;
        this.price = newPrice;
        return "Successfully upgraded to " + newPlan + " plan";
    }

    // Revert to the original plan and price
    public void revertToOriginalState() {
        this.plan = originalPlan;
        this.price = originalPrice;
        this.isEligibleForUpgrade = false;
        this.removalReason = ""; 
        System.out.println("Member reverted to original state: Plan - " + this.plan + ", Price - $" + this.price);
    }

    /**
     * This function allows the member to revert back to basic plan if not eligible for upgrade
     */ 
    public void revertRegularMember(String removalReason) {
        if (this.plan.equalsIgnoreCase("Basic") && !isEligibleForUpgrade) {
            return;  
        }

        revertToOriginalState(); 
        this.removalReason = removalReason;
        System.out.println("Member reverted to regular plan (Basic). Removal reason: " + removalReason);
    }

    @Override
    public String toString() {
        return super.toString() + "\nPlan: " + plan + "\nPrice: $" + price + 
               "\nReferral Source: " + referralSource + 
               (removalReason.isEmpty() ? "" : "\nRemoval Reason: " + removalReason);
    }
}