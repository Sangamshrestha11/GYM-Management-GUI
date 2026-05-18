 /**
 * Abstract class representing a gym member.
 * This class contains common properties and behaviors shared by all types of gym members.
 */
abstract class GymMember {
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    protected int memberId;  

     /**
     * Constructs a GymMember with the specified details.
     *
     * @param id                  the member's ID
     * @param name                the member's name
     * @param location            the member's location
     * @param phone               the member's phone number
     * @param email               the member's email address
     * @param gender              the member's gender
     * @param DOB                 the member's date of birth
     * @param membershipStartDate the date the membership started
     * @param attendance          the number of times the member has attended
     * @param loyaltyPoints       the loyalty points accumulated
     * @param activeStatus        whether the membership is currently active
     */
    public GymMember(int id, String name, String location, String phone, String email, String gender, String DOB,
                    String membershipStartDate, int attendance, double loyaltyPoints, boolean activeStatus) {
        this.id = id;
        this.memberId = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = attendance;
        this.loyaltyPoints = loyaltyPoints;
        this.activeStatus = activeStatus;
    }
    
    public void activateMember() {
        activeStatus = true;
    }

    public void deactivateMember() {
        activeStatus = false;
    }

    public boolean isActive() {
        return activeStatus;
    }

    public void recordAttendance() {
        if (activeStatus) {
            attendance++;
            loyaltyPoints += 5;
            System.out.println("Attendance recorded for " + name + ". Total attendance: " + attendance);
        } else {
            System.out.println("Cannot record attendance. Member is inactive.");
        }
    }
    
    public void resetMember() {
        attendance = 0;
        loyaltyPoints = 0.0;
        activeStatus = false;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return "Name: " + name + "\nID: " + id + "\nLocation: " + location + 
               "\nPhone: " + phone + "\nEmail: " + email + "\nGender: " + gender + 
               "\nDOB: " + DOB + "\nMember Since: " + membershipStartDate + 
               "\nAttendance: " + attendance + "\nLoyalty Points: " + loyaltyPoints + 
               "\nStatus: " + (activeStatus ? "Active" : "Inactive");
    }
}