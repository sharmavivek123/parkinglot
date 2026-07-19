package src2025.src_2026_parkingalot.dto;

public class User {
    private String name;
    private String mobileNumber;


    public User(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public User() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}
