/**
 * Represents a premium member of the gym who has access to a personal trainer and additional features.
 * This class extends {@link GymMember} and adds payment and discount functionality specific to premium members.
 */
class PremiumMember extends GymMember {
    private final double premiumCharge = 10000;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    
    /**
     * Constructs a PremiumMember with the given details.
     *
     * @param id the unique ID of the member
     * @param name the name of the member
     * @param location the member's location
     * @param phone the member's phone number
     * @param email the member's email address
     * @param gender the member's gender
     * @param DOB the member's date of birth
     * @param membershipStartDate the date when membership starts
     * @param personalTrainer the assigned personal trainer's name
     */
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, 
                        String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate, 0, 0.0, true);
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    public void markAttendance() {
        System.out.println("Attendance marked for Premium Member: " + name);
    }

    public String getPersonalTrainer() {
        return personalTrainer;
    }

    public boolean isFullPayment() {
        return isFullPayment;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public String payDueAmount(double amount) {
        if (isFullPayment) {
            return "Payment already fulfilled.";
        }

        this.paidAmount += amount;

        if (this.paidAmount > premiumCharge) {
            this.paidAmount -= amount;
            return "Payment exceeds the premium charge. Transaction canceled.";
        }

        if (this.paidAmount == premiumCharge) {
            this.isFullPayment = true;
        }

        double remainingAmount = premiumCharge - this.paidAmount;
        return "Payment successful. Remaining balance: $" + remainingAmount;
    }

        public double calculateDiscount() {
        if (isFullPayment) {
            this.discountAmount = 0.10 * premiumCharge;
            System.out.println("Discount calculated: $" + discountAmount);
            return discountAmount;
        } else {
            System.out.println("No discount available until full payment is made.");
            return 0.0;
        }
    }

    
    
    public void revertPremiumMember() {
        resetMember();
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    @Override
    public String toString() {
        return super.toString() + "\nPersonal Trainer: " + personalTrainer + 
               "\nPaid Amount: $" + paidAmount + "\nFull Payment: " + (isFullPayment ? "Yes" : "No") + 
               "\nRemaining Amount: $" + (premiumCharge - paidAmount) + 
               (isFullPayment ? "\nDiscount Amount(10%): $" + discountAmount : "");
    }
}