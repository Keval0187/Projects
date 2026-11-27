package operations;

import database.DBConnection;
import datastructure.DataStructure;
import entity.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class UserOperations {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    private Scanner sc;
    private DataStructure ds;

    public UserOperations() {
        conn = DBConnection.getConnection();
        sc = new Scanner(System.in);
        ds = new DataStructure();
    }

    public void userMenu() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("              USER MANAGEMENT");
            System.out.println("========================================================");
            System.out.println("1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Search User");
            System.out.println("4. Update User");
            System.out.println("5. Delete User");
            System.out.println("6. Back");
            System.out.println("========================================================");
            System.out.print("Enter Choice : ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid Choice. Enter Again : ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addUser();
                    break;
                case 2:
                    viewUsers();
                    break;
                case 3:
                    searchUser();
                    break;
                case 4:
                    updateUser();
                    break;
                case 5:
                    deleteUser();
                    break;
                case 6:
                    System.out.println("\nReturning To Main Menu...");
                    break;
                default:
                    System.out.println("\nInvalid Choice.");
            }
        } while (choice != 6);
    }

    private String validateName() {
        String name;
        while (true) {
            System.out.print("Enter Full Name : ");
            name = sc.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name Cannot Be Empty.");
                continue;
            }
            if (!name.matches("[A-Za-z ]+")) {
                System.out.println("Only Alphabets And Spaces Are Allowed.");
                continue;
            }
            if (name.length() < 3 || name.length() > 50) {
                System.out.println("Name Must Be Between 3 To 50 Characters.");
                continue;
            }
            return name;
        }
    }

    private String validateEmail() {
        String email;
        while (true) {
            System.out.print("Enter Email : ");
            email = sc.nextLine().trim();

            if (email.isEmpty()) {
                System.out.println("Email Cannot Be Empty.");
                continue;
            }
            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                System.out.println("Invalid Email Format.");
                continue;
            }
            return email;
        }
    }

    private String validatePhone() {
        String phone;
        while (true) {
            System.out.print("Enter Mobile Number : ");
            phone = sc.nextLine().trim();

            if (!phone.matches("[6-9][0-9]{9}")) {
                System.out.println("Enter Valid 10 Digit Mobile Number.");
                continue;
            }
            return phone;
        }
    }

    private String validateStatus() {
        while (true) {
            System.out.print("Enter Status (Active/Inactive) : ");
            String status = sc.nextLine().trim();

            if (status.equalsIgnoreCase("Active")) {
                return "Active";
            }
            if (status.equalsIgnoreCase("Inactive")) {
                return "Inactive";
            }
            System.out.println("Invalid Status.");
        }
    }

    private String validateRole() {
        while (true) {
            System.out.println("\n1. Admin");
            System.out.println("2. Organizer");
            System.out.print("Choose Role : ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    return "Admin";
                case "2":
                    return "Organizer";
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    private String validateDepartment() {
        String department;
        while (true) {
            System.out.print("Enter Department : ");
            department = sc.nextLine().trim();

            if (department.isEmpty()) {
                System.out.println("Department Cannot Be Empty.");
                continue;
            }
            return department;
        }
    }

    private String validatePassword() {
        String password;
        while (true) {
            System.out.println("\nPassword Rules");
            System.out.println("Minimum 8 Characters");
            System.out.println("Maximum 20 Characters");
            System.out.println("At Least 1 Uppercase Letter");
            System.out.println("At Least 1 Lowercase Letter");
            System.out.println("At Least 1 Number");
            System.out.println("At Least 1 Special Character");
            System.out.print("\nEnter Password : ");
            password = sc.nextLine();

            if (password.length() < 8) {
                System.out.println("Password Must Contain At Least 8 Characters.");
                continue;
            }
            if (password.length() > 20) {
                System.out.println("Password Cannot Exceed 20 Characters.");
                continue;
            }
            if (!password.matches(".*[A-Z].*")) {
                System.out.println("Password Must Contain At Least One Uppercase Letter.");
                continue;
            }
            if (!password.matches(".*[a-z].*")) {
                System.out.println("Password Must Contain At Least One Lowercase Letter.");
                continue;
            }
            if (!password.matches(".*\\d.*")) {
                System.out.println("Password Must Contain At Least One Number.");
                continue;
            }
            if (!password.matches(".*[@#$%^&+=!].*")) {
                System.out.println("Password Must Contain At Least One Special Character.");
                continue;
            }

            System.out.println("Password Strength : " + calculatePasswordStrength(password) + "/10");
            return password;
        }
    }

    private int calculatePasswordStrength(String password) {
        int score = 0;
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;
        if (password.matches(".*[A-Z].*")) score += 2;
        if (password.matches(".*[a-z].*")) score += 2;
        if (password.matches(".*\\d.*")) score += 2;
        if (password.matches(".*[@#$%^&+=!].*")) score += 2;
        if (score > 10) score = 10;
        return score;
    }

    private void confirmPassword(String password) {
        while (true) {
            System.out.print("Confirm Password : ");
            String confirmPassword = sc.nextLine();

            if (password.equals(confirmPassword)) {
                System.out.println("Password Confirmed Successfully.");
                return;
            }
            System.out.println("Passwords Do Not Match.");
        }
    }

    private boolean isDuplicateEmail(String email) {
        try {
            String query = "SELECT Email FROM Users WHERE Email = ?";
            ps = conn.prepareStatement(query);
            ps.setString(1, email);
            rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    private boolean isDuplicatePhone(String phone) {
        try {
            String query = "SELECT Phone FROM Users WHERE Phone = ?";
            ps = conn.prepareStatement(query);
            ps.setString(1, phone);
            rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    private void addUser() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                ADD NEW USER");
            System.out.println("========================================================");

            User user = new User();
            user.setFullName(validateName());

            String email;
            while (true) {
                email = validateEmail();
                if (isDuplicateEmail(email)) {
                    System.out.println("Email Already Exists.");
                    continue;
                }
                break;
            }
            user.setEmail(email);

            String phone;
            while (true) {
                phone = validatePhone();
                if (isDuplicatePhone(phone)) {
                    System.out.println("Mobile Number Already Exists.");
                    continue;
                }
                break;
            }
            user.setPhone(phone);

            String password = validatePassword();
            confirmPassword(password);
            user.setPassword(password);
            user.setRole(validateRole());
            user.setDepartment(validateDepartment());
            user.setStatus(validateStatus());

            String query = "INSERT INTO Users(FullName,Email,Password,Role,Phone,Department,Status) VALUES(?,?,?,?,?,?,?)";
            ps = conn.prepareStatement(query);
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());
            ps.setString(5, user.getPhone());
            ps.setString(6, user.getDepartment());
            ps.setString(7, user.getStatus());

            int result = ps.executeUpdate();
            if (result > 0) {
                ds.addUser(user);
                System.out.println("\n========================================================");
                System.out.println("User Added Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("\nUnable To Add User.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void viewUsers() {
        try {
            ds.getUserList().clear();
            String query = "SELECT * FROM Users ORDER BY UserID";
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();

            while (rs.next()) {
                User user = new User();
                user.setUserID(rs.getInt("UserID"));
                user.setFullName(rs.getString("FullName"));
                user.setEmail(rs.getString("Email"));
                user.setPassword(rs.getString("Password"));
                user.setRole(rs.getString("Role"));
                user.setPhone(rs.getString("Phone"));
                user.setDepartment(rs.getString("Department"));
                user.setStatus(rs.getString("Status"));
                ds.addUser(user);
            }

            if (ds.getUserList().isEmpty()) {
                System.out.println("\n========================================================");
                System.out.println("No User Records Found.");
                System.out.println("========================================================");
                return;
            }

            System.out.println("\n==========================================================================================================================");
            System.out.printf("%-8s %-25s %-30s %-12s %-15s %-18s %-12s%n", "ID", "Name", "Email", "Role", "Phone", "Department", "Status");
            System.out.println("==========================================================================================================================");

            for (User user : ds.getUserList()) {
                System.out.printf("%-8d %-25s %-30s %-12s %-15s %-18s %-12s%n",
                        user.getUserID(),
                        user.getFullName(),
                        user.getEmail(),
                        user.getRole(),
                        user.getPhone(),
                        user.getDepartment(),
                        user.getStatus());
            }
            System.out.println("==========================================================================================================================");
            System.out.println("Total Users : " + ds.totalUsers());
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void searchUser() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("                SEARCH USER");
            System.out.println("========================================================");
            System.out.println("1. Search By User ID");
            System.out.println("2. Search By Full Name");
            System.out.println("3. Search By Email");
            System.out.println("4. Search By Mobile Number");
            System.out.println("5. Back");
            System.out.println("========================================================");
            System.out.print("Enter Choice : ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid Choice. Enter Again : ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    searchByUserID();
                    break;
                case 2:
                    searchByName();
                    break;
                case 3:
                    searchByEmail();
                    break;
                case 4:
                    searchByPhone();
                    break;
                case 5:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 5);
    }

    private void searchByUserID() {
        try {
            System.out.print("Enter User ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            String query = "SELECT * FROM Users WHERE UserID=?";
            ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setUserID(rs.getInt("UserID"));
                user.setFullName(rs.getString("FullName"));
                user.setEmail(rs.getString("Email"));
                user.setPassword(rs.getString("Password"));
                user.setRole(rs.getString("Role"));
                user.setPhone(rs.getString("Phone"));
                user.setDepartment(rs.getString("Department"));
                user.setStatus(rs.getString("Status"));
                System.out.println(user);
            } else {
                System.out.println("User Not Found.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void searchByName() {
        try {
            System.out.print("Enter Full Name : ");
            String name = sc.nextLine();

            String query = "SELECT * FROM Users WHERE FullName LIKE ?";
            ps = conn.prepareStatement(query);
            ps.setString(1, "%" + name + "%");
            rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                User user = new User();
                user.setUserID(rs.getInt("UserID"));
                user.setFullName(rs.getString("FullName"));
                user.setEmail(rs.getString("Email"));
                user.setPassword(rs.getString("Password"));
                user.setRole(rs.getString("Role"));
                user.setPhone(rs.getString("Phone"));
                user.setDepartment(rs.getString("Department"));
                user.setStatus(rs.getString("Status"));
                System.out.println(user);
            }

            if (!found) {
                System.out.println("User Not Found.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void searchByEmail() {
        try {
            System.out.print("Enter Email : ");
            String email = sc.nextLine();

            String query = "SELECT * FROM Users WHERE Email=?";
            ps = conn.prepareStatement(query);
            ps.setString(1, email);
            rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setUserID(rs.getInt("UserID"));
                user.setFullName(rs.getString("FullName"));
                user.setEmail(rs.getString("Email"));
                user.setPassword(rs.getString("Password"));
                user.setRole(rs.getString("Role"));
                user.setPhone(rs.getString("Phone"));
                user.setDepartment(rs.getString("Department"));
                user.setStatus(rs.getString("Status"));
                System.out.println(user);
            } else {
                System.out.println("User Not Found.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void searchByPhone() {
        try {
            System.out.print("Enter Mobile Number : ");
            String phone = sc.nextLine();

            String query = "SELECT * FROM Users WHERE Phone=?";
            ps = conn.prepareStatement(query);
            ps.setString(1, phone);
            rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setUserID(rs.getInt("UserID"));
                user.setFullName(rs.getString("FullName"));
                user.setEmail(rs.getString("Email"));
                user.setPassword(rs.getString("Password"));
                user.setRole(rs.getString("Role"));
                user.setPhone(rs.getString("Phone"));
                user.setDepartment(rs.getString("Department"));
                user.setStatus(rs.getString("Status"));
                System.out.println(user);
            } else {
                System.out.println("User Not Found.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void updateUser() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                 UPDATE USER");
            System.out.println("========================================================");
            System.out.print("Enter User ID : ");
            int userID = sc.nextInt();
            sc.nextLine();

            String checkQuery = "SELECT * FROM Users WHERE UserID=?";
            ps = conn.prepareStatement(checkQuery);
            ps.setInt(1, userID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("User Not Found.");
                return;
            }

            System.out.println("\nCurrent User Details");
            System.out.println("--------------------------------------------------------");
            System.out.println("Name       : " + rs.getString("FullName"));
            System.out.println("Email      : " + rs.getString("Email"));
            System.out.println("Role       : " + rs.getString("Role"));
            System.out.println("Phone      : " + rs.getString("Phone"));
            System.out.println("Department : " + rs.getString("Department"));
            System.out.println("Status     : " + rs.getString("Status"));
            System.out.println("--------------------------------------------------------");

            User user = new User();
            user.setUserID(userID);
            user.setFullName(validateName());

            String email;
            while (true) {
                email = validateEmail();
                String query = "SELECT UserID FROM Users WHERE Email=? AND UserID<>?";
                PreparedStatement temp = conn.prepareStatement(query);
                temp.setString(1, email);
                temp.setInt(2, userID);
                ResultSet result = temp.executeQuery();

                if (result.next()) {
                    System.out.println("Email Already Exists.");
                } else {
                    result.close();
                    temp.close();
                    break;
                }
                result.close();
                temp.close();
            }
            user.setEmail(email);

            String phone;
            while (true) {
                phone = validatePhone();
                String query = "SELECT UserID FROM Users WHERE Phone=? AND UserID<>?";
                PreparedStatement temp = conn.prepareStatement(query);
                temp.setString(1, phone);
                temp.setInt(2, userID);
                ResultSet result = temp.executeQuery();

                if (result.next()) {
                    System.out.println("Mobile Number Already Exists.");
                } else {
                    result.close();
                    temp.close();
                    break;
                }
                result.close();
                temp.close();
            }
            user.setPhone(phone);

            String password = validatePassword();
            confirmPassword(password);
            user.setPassword(password);
            user.setRole(validateRole());
            user.setDepartment(validateDepartment());
            user.setStatus(validateStatus());

            String updateQuery = "UPDATE Users SET FullName=?,Email=?,Password=?,Role=?,Phone=?,Department=?,Status=? WHERE UserID=?";
            ps = conn.prepareStatement(updateQuery);
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());
            ps.setString(5, user.getPhone());
            ps.setString(6, user.getDepartment());
            ps.setString(7, user.getStatus());
            ps.setInt(8, userID);

            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("\n========================================================");
                System.out.println("User Updated Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("Unable To Update User.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void deleteUser() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                 DELETE USER");
            System.out.println("========================================================");
            System.out.print("Enter User ID : ");
            int userID = sc.nextInt();
            sc.nextLine();

            String checkQuery = "SELECT * FROM Users WHERE UserID=?";
            ps = conn.prepareStatement(checkQuery);
            ps.setInt(1, userID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("User Not Found.");
                return;
            }

            System.out.println("\nUser Details");
            System.out.println("--------------------------------------------------------");
            System.out.println("User ID     : " + rs.getInt("UserID"));
            System.out.println("Full Name   : " + rs.getString("FullName"));
            System.out.println("Email       : " + rs.getString("Email"));
            System.out.println("Role        : " + rs.getString("Role"));
            System.out.println("Phone       : " + rs.getString("Phone"));
            System.out.println("Department  : " + rs.getString("Department"));
            System.out.println("Status      : " + rs.getString("Status"));
            System.out.println("--------------------------------------------------------");
            System.out.print("\nAre You Sure You Want To Delete This User? (Y/N) : ");
            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("Y")) {
                System.out.println("Delete Operation Cancelled.");
                return;
            }

            String deleteQuery = "DELETE FROM Users WHERE UserID=?";
            ps = conn.prepareStatement(deleteQuery);
            ps.setInt(1, userID);

            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("\n========================================================");
                System.out.println("User Deleted Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("Unable To Delete User.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}