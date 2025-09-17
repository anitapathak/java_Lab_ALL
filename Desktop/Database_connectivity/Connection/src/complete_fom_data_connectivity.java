import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class complete_fom_data_connectivity implements ActionListener {
    JFrame frame;
    JTextField tf1, tf2, tf5;
    JRadioButton jb1, jb2, jb3;
    JComboBox<String> j1;
    JCheckBox jc;
    JButton insertBtn, updateBtn, deleteBtn, selectBtn;

    public complete_fom_data_connectivity() {
        frame = new JFrame("Student Form");
        frame.setSize(600, 500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(50, 50, 100, 30);
        frame.add(l1);
        tf1 = new JTextField();
        tf1.setBounds(150, 50, 200, 30);
        frame.add(tf1);

        JLabel l2 = new JLabel("CRN:");
        l2.setBounds(50, 100, 100, 30);
        frame.add(l2);
        tf2 = new JTextField();
        tf2.setBounds(150, 100, 200, 30);
        frame.add(tf2);

        JLabel l3 = new JLabel("Email:");
        l3.setBounds(50, 150, 100, 30);
        frame.add(l3);
        tf5 = new JTextField();
        tf5.setBounds(150, 150, 200, 30);
        frame.add(tf5);

        JLabel l4 = new JLabel("Gender:");
        l4.setBounds(50, 200, 100, 30);
        frame.add(l4);
        jb1 = new JRadioButton("Male");
        jb1.setBounds(150, 200, 70, 30);
        frame.add(jb1);
        jb2 = new JRadioButton("Female");
        jb2.setBounds(230, 200, 80, 30);
        frame.add(jb2);
        jb3 = new JRadioButton("Other");
        jb3.setBounds(320, 200, 80, 30);
        frame.add(jb3);

        ButtonGroup bg = new ButtonGroup();
        bg.add(jb1);
        bg.add(jb2);
        bg.add(jb3);

        JLabel l5 = new JLabel("Blood Group:");
        l5.setBounds(50, 250, 100, 30);
        frame.add(l5);
        String[] bloodGroups = {"Select", "A+", "A-", "B+", "B-", "O+", "O-", "AB+"};
        j1 = new JComboBox<>(bloodGroups);
        j1.setBounds(150, 250, 100, 30);
        frame.add(j1);

        jc = new JCheckBox("I accept data submission.");
        jc.setBounds(50, 290, 250, 30);
        frame.add(jc);

        insertBtn = new JButton("Insert");
        insertBtn.setBounds(50, 340, 100, 30);
        insertBtn.addActionListener(this);
        frame.add(insertBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(160, 340, 100, 30);
        updateBtn.addActionListener(this);
        frame.add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(270, 340, 100, 30);
        deleteBtn.addActionListener(this);
        frame.add(deleteBtn);

        selectBtn = new JButton("Select");
        selectBtn.setBounds(380, 340, 100, 30);
        selectBtn.addActionListener(this);
        frame.add(selectBtn);
        
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new complete_fom_data_connectivity();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        try  {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", "root", "anita346");
            if (e.getSource() == insertBtn) {
                    if (!jc.isSelected()) {
                    JOptionPane.showMessageDialog(frame, "Please accept the checkbox.");
                    return;
                }

                
                String name = tf1.getText();
                String crn = tf2.getText();
                String email = tf5.getText();
                String gender = jb1.isSelected() ? "Male" : jb2.isSelected() ? "Female" : jb3.isSelected() ? "Other" : "";
                String blood = (String) j1.getSelectedItem();

                String query = "INSERT INTO student_form (name, crn, email, gender, blood_group) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setString(1, name);
                stmt.setString(2, crn);
                stmt.setString(3, email);
                stmt.setString(4, gender);
                stmt.setString(5, blood);
                stmt.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Data inserted successfully.");
            }
        
            else if (e.getSource() == updateBtn) {
                String uid = JOptionPane.showInputDialog(frame, "Enter CRN to update:");
                String field = JOptionPane.showInputDialog(frame, "Enter field to update (name, email, gender, blood_group):");
                String newValue = JOptionPane.showInputDialog(frame, "Enter new value for " + field + ":");

                String query = "UPDATE student_form SET " + field + " = ? WHERE crn = ?";
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setString(1, newValue);
                stmt.setString(2, uid);
                int rows = stmt.executeUpdate();

                JOptionPane.showMessageDialog(frame, rows > 0 ? "Record updated." : "CRN not found.");
            }

            else if (e.getSource() == deleteBtn) {
                String crn = JOptionPane.showInputDialog(frame, "Enter CRN to delete:");
                String query = "DELETE FROM student_form WHERE crn = ?";
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setString(1, crn);
                int rows = stmt.executeUpdate();

                JOptionPane.showMessageDialog(frame, rows > 0 ? "Record deleted." : "CRN not found.");
            }

            else if (e.getSource() == selectBtn) {
                String query = "SELECT * FROM student_form";
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query);

                System.out.println("--------- Student Records ---------");
                while (rs.next()) {
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("CRN: " + rs.getString("crn"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Gender: " + rs.getString("gender"));
                    System.out.println("Blood Group: " + rs.getString("blood_group"));
                    System.out.println("-----------------------------------");
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    }
}


