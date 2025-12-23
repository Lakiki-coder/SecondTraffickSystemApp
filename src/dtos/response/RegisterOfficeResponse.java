package dtos.response;

public class RegisterOfficeResponse {



    /*
    private String massage;
    private int officerId;
    private
     */
    private String officerName;
    private String officerAge;
    private String officerAddress;
    private String officerEmail;
    private String officerPhone;


    public String getOfficerName() {
        return officerName;
    }
    public void setOfficerName(String officerName) {
        this.officerName = officerName;
    }
    public String getOfficerAge() {
        return officerAge;
    }
    public void setOfficerAge(String officerAge) {
        this.officerAge = officerAge;
    }
    public String getAddress() {
        return officerAddress;
    }
    public void setOfficerAddress(String address) {
        this.officerAddress = address;
    }
    public String getOfficerEmail() {
        return officerEmail;
    }
    public void setOfficerEmail(String officerEmail) {
        this.officerEmail = officerEmail;
    }
    public String getOfficerPhone() {
        return officerPhone;
    }
    public void setOfficerPhone(String officerPhone) {
        this.officerPhone = officerPhone;
    }

}
