import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MentorMenteeApp extends JFrame {
    Connection conn;

    JTextField mentorNameField = new JTextField(15);
    JTextField mentorExpertiseField = new JTextField(15);
    JButton addMentorBtn = new JButton("Add Mentor");

    JTextField menteeNameField = new JTextField(15);
    JTextField menteeInterestField = new JTextField(15);
    JComboBox<String> mentorDropdown = new JComboBox<>();
    JButton addMenteeBtn = new JButton("Add Mentee");

    public MentorMenteeApp() {
        setTitle("Mentor-Mentee Allocation");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2));

        connectDB();
        loadMentors();

        add(new JLabel("Mentor Name:"));
        add(mentorNameField);
        add(new JLabel("Expertise:"));
        add(mentorExpertiseField);
        add(addMentorBtn);

        add(new JLabel("Mentee Name:"));
        add(menteeNameField);
        add(new JLabel("Interest:"));
        add(menteeInterestField);
        add(new JLabel("Select Mentor:"));
        add(mentorDropdown);
        add(addMenteeBtn);

        addMentorBtn.addActionListener(e -> addMentor());
        addMenteeBtn.addActionListener(e -> addMentee());

        setVisible(true);
    }

    void connectDB() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mentor_mentee_db", "root", "nishanthi_81220");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Failed: " + e.getMessage());
        }
    }

    void loadMentors() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT mentor_id, name FROM mentors");
            while (rs.next()) {
                mentorDropdown.addItem(rs.getInt("mentor_id") + " - " + rs.getString("name"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading mentors: " + e.getMessage());
        }
    }

    void addMentor() {
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO mentors (name, expertise) VALUES (?, ?)");
            ps.setString(1, mentorNameField.getText());
            ps.setString(2, mentorExpertiseField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Mentor added!");
            mentorDropdown.removeAllItems();
            loadMentors();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding mentor: " + e.getMessage());
        }
    }

    void addMentee() {
        try {
            String selected = (String) mentorDropdown.getSelectedItem();
            int mentorId = Integer.parseInt(selected.split(" - ")[0]);

            PreparedStatement ps = conn.prepareStatement("INSERT INTO mentees (name, interest, mentor_id) VALUES (?, ?, ?)");
            ps.setString(1, menteeNameField.getText());
            ps.setString(2, menteeInterestField.getText());
            ps.setInt(3, mentorId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Mentee added!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding mentee: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new MentorMenteeApp();
    }
}