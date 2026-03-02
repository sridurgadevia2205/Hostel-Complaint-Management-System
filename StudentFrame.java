import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentFrame extends JFrame {

    JTextArea complaintArea;
    JButton submitBtn;
    String username;

    public StudentFrame(String username) {
        this.username = username;

        setTitle("Student Panel");
        setSize(400,300);
        setLayout(new BorderLayout());

        complaintArea = new JTextArea();
        add(new JScrollPane(complaintArea), BorderLayout.CENTER);

        submitBtn = new JButton("Submit Complaint");
        add(submitBtn, BorderLayout.SOUTH);

        submitBtn.addActionListener(e -> submitComplaint());

        setVisible(true);
    }

    private void submitComplaint() {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO complaints (student_name, description, status) VALUES (?, ?, 'Pending')";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, complaintArea.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Complaint Submitted");
            complaintArea.setText("");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}