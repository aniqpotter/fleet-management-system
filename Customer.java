package fleetmanagement;

/**
 * Collaborative Class 1: Customer
 * Purpose: Encapsulates renter details and loyalty membership status.
 */
public class Customer {
    private String customerId;
    private String fullName;
    private String licenseNumber;
    private boolean isLoyaltyMember;

    public Customer(String customerId, String fullName, String licenseNumber, boolean isLoyaltyMember) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.licenseNumber = licenseNumber;
        this.isLoyaltyMember = isLoyaltyMember;
    }

    public String getCustomerId() { return customerId; }
    public String getFullName() { return fullName; }
    public String getLicenseNumber() { return licenseNumber; }
    public boolean isLoyaltyMember() { return isLoyaltyMember; }

    public void setLoyaltyMember(boolean loyaltyMember) {
        this.isLoyaltyMember = loyaltyMember;
    }

    public boolean hasValidLicense() {
        return licenseNumber != null && licenseNumber.length() >= 6;
    }
}