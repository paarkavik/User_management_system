package com.myapp.service;

import java.sql.*;
import java.util.Scanner;

import com.myapp.db.DBConnection;
import com.myapp.exception.CustomException;
import com.myapp.model.User;
import com.myapp.security.PasswordUtils;
import com.myapp.util.ConsoleColors;

public class UserService {

    // Register
    public void register(User user) throws CustomException {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO users (name, email, password, dob, age, aadhar, phone, address) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, PasswordUtils.hashPassword(user.getPassword()));
            ps.setString(4, user.getDob());
            ps.setInt(5, user.getAge());
            ps.setString(6, user.getAadhar());
            ps.setString(7, user.getPhone());
            ps.setString(8, user.getAddress());

            ps.executeUpdate();
            System.out.println(ConsoleColors.GREEN_BOLD + "✅ User registered successfully!" + ConsoleColors.RESET);
        } catch (Exception e) {
            throw new CustomException("❌ Registration failed: " + e.getMessage());
        }
    }

    
 // Login and show profile
    public void login(String email, String password) throws CustomException {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM users WHERE email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String hashedPass = rs.getString("password");
                if (hashedPass.equals(PasswordUtils.hashPassword(password))) {
                    System.out.println(ConsoleColors.GREEN_BOLD + "✅ Login successful!" + ConsoleColors.RESET);

                    // Show user profile
                    System.out.println(ConsoleColors.CYAN_BOLD + "\n===== USER PROFILE =====" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.BLACK_BOLD+"ID       : " + rs.getInt("id")+ ConsoleColors.RESET);
                    System.out.println(ConsoleColors.BLACK_BOLD+"Name     : " + rs.getString("name")+ ConsoleColors.RESET);
                    System.out.println(ConsoleColors.BLACK_BOLD+"Email    : " + rs.getString("email")+ ConsoleColors.RESET);
                    System.out.println(ConsoleColors.BLACK_BOLD+"DOB      : " + rs.getDate("dob")+ ConsoleColors.RESET);
                    System.out.println(ConsoleColors.BLACK_BOLD+"Age      : " + rs.getInt("age")+ ConsoleColors.RESET);
                    System.out.println(ConsoleColors.BLACK_BOLD+"Aadhar   : " + rs.getString("aadhar")+ ConsoleColors.RESET);
                    System.out.println(ConsoleColors.BLACK_BOLD+"Phone    : " + rs.getString("phone")+ ConsoleColors.RESET);
                    System.out.println(ConsoleColors.BLACK_BOLD+"Address  : " + rs.getString("address")+ ConsoleColors.RESET);
                    System.out.println(ConsoleColors.BLACK_BOLD+"Created  : " + rs.getTimestamp("created_at")+ ConsoleColors.RESET);
                    System.out.println(ConsoleColors.CYAN_BOLD + "=========================\n" + ConsoleColors.RESET);

                } else {
                    throw new CustomException("❌ Invalid password.");
                }
            } else {
                throw new CustomException("❌ No user found with this email.");
            }
        } catch (Exception e) {
            throw new CustomException("❌ Login failed: " + e.getMessage());
        }
    }


    // Update (multi-field like checkboxes)
    public void update(String email, String password, Scanner sc) throws CustomException {
        try (Connection con = DBConnection.getConnection()) {
            String checkSql = "SELECT * FROM users WHERE email = ? AND password = ?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, email);
            checkPs.setString(2, PasswordUtils.hashPassword(password));
            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                throw new CustomException("❌ Invalid email or password. Cannot update.");
            }

            System.out.println(ConsoleColors.CYAN_BOLD + "\nWhich details do you want to update?" + ConsoleColors.RESET);
            System.out.println("1. Name");
            System.out.println("2. Password");
            System.out.println("3. Age");
            System.out.println("4. Phone");
            System.out.println("5. Address");
            System.out.println("Enter choices separated by commas (e.g., 1,2,5): ");
            String[] choices = sc.nextLine().split(",");

            for (String choice : choices) {
                choice = choice.trim();
                switch (choice) {
                    case "1":
                        System.out.print("Enter new Name: ");
                        String newName = sc.nextLine();
                        updateField(con, email, "name", newName);
                        break;
                    case "2":
                        System.out.print("Enter new Password: ");
                        String newPass = PasswordUtils.hashPassword(sc.nextLine());
                        updateField(con, email, "password", newPass);
                        break;
                    case "3":
                        System.out.print("Enter new Age: ");
                        int newAge = Integer.parseInt(sc.nextLine());
                        updateField(con, email, "age", String.valueOf(newAge));
                        break;
                    case "4":
                        System.out.print("Enter new Phone: ");
                        String newPhone = sc.nextLine();
                        updateField(con, email, "phone", newPhone);
                        break;
                    case "5":
                        System.out.print("Enter new Address: ");
                        String newAddress = sc.nextLine();
                        updateField(con, email, "address", newAddress);
                        break;
                    default:
                        System.out.println(ConsoleColors.YELLOW_BOLD + "⚠️ Invalid choice: " + choice + ConsoleColors.RESET);
                }
            }

            System.out.println(ConsoleColors.GREEN_BOLD + "✅ User details updated successfully!" + ConsoleColors.RESET);

        } catch (Exception e) {
            throw new CustomException("❌ Update failed: " + e.getMessage());
        }
    }

    private void updateField(Connection con, String email, String field, String value) throws Exception {
        String sql = "UPDATE users SET " + field + " = ? WHERE email = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, value);
        ps.setString(2, email);
        ps.executeUpdate();
    }

    // Delete
    public void delete(String email, String password) throws CustomException {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM users WHERE email = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, PasswordUtils.hashPassword(password));
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(ConsoleColors.RED_BOLD + "🗑️ User deleted successfully!" + ConsoleColors.RESET);
            } else {
                throw new CustomException("❌ Invalid email or password. Cannot delete.");
            }
        } catch (Exception e) {
            throw new CustomException("❌ Delete failed: " + e.getMessage());
        }
    }
}
