package entity;

public class User {
    private int userID;
    private String fullName;
    private String email;
    private String password;
    private String role;
    private String phone;
    private String department;
    private String status;

    public User() {}

    public User(int userID, String fullName, String email, String password, String role, String phone, String department, String status) {
        this.userID = userID;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.phone = phone;
        this.department = department;
        this.status = status;
    }

    public int getUserID() { return userID; }
    public void setUserID(int userID) { this.userID = userID; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "\n========================================================"
                + "\nUser ID      : " + userID
                + "\nFull Name    : " + fullName
                + "\nEmail        : " + email
                + "\nPassword     : " + password
                + "\nRole         : " + role
                + "\nPhone        : " + phone
                + "\nDepartment   : " + department
                + "\nStatus       : " + status
                + "\n========================================================";
    }
}