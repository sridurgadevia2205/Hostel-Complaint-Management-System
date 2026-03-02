import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AdminFrame extends JFrame {

    JTextArea displayArea;
    JButton refreshBtn;

    public AdminFrame() {
        setTitle("Admin Panel");
        setSize(500,400);
        setLayout(new BorderLayout());

        displayArea = new JTextArea();
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        refreshBtn = new JButton("Refresh Complaints");
        add(refreshBtn, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> loadComplaints());

        setVisible(true);
        loadComplaints();
    }

    private void loadComplaints() {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM complaints";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            displayArea.setText("");

            while (rs.next()) {
                displayArea.append(
                    "ID: " + rs.getInt("id") +
                    "\nStudent: " + rs.getString("student_name") +
                    "\nComplaint: " + rs.getString("description") +
                    "\nStatus: " + rs.getString("status") +
                    "\n------------------------\n"
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}