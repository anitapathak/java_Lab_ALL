
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.*;  // Import JDBC classes
import java.util.Scanner;

public class formformate implements ActionListener {
    private static String uid;
    JLabel l1, l2, l3, l4, l6, l7;
    JRadioButton jb1, jb2, jb3;
    JTextField tf1, tf2, tf3, tf4, tf5;
    JComboBox j1;
    JCheckBox jc;
    JButton btn;
    JFrame frame;
    static String n;
    String Roll;
    static String E;
    static String gen;
    static String blod;

    public formformate() {
        frame = new JFrame();
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l1 = new JLabel("Name: ");
        l1.setBounds(50, 50, 100, 30);
        frame.add(l1);

        tf1 = new JTextField();
        tf1.setBounds(180, 50, 100, 30);
        frame.add(tf1);

        l2 = new JLabel("CRN:");
        l2.setBounds(50, 100, 100, 30);
        frame.add(l2);

        tf2 = new JTextField();
        tf2.setBounds(180, 100, 100, 30);
        frame.add(tf2);

        l7 = new JLabel("Email:");
        l7.setBounds(50, 150, 100, 30);
        frame.add(l7);

        tf5 = new JTextField();
        tf5.setBounds(180, 150, 200, 30);
        frame.add(tf5);

        l3 = new JLabel("Gender:");
        l3.setBounds(50, 200, 100, 30);
        frame.add(l3);

        jb1 = new JRadioButton("Male");
        jb1.setBounds(180, 200, 80, 30);
        frame.add(jb1);

        jb2 = new JRadioButton("Female");
        jb2.setBounds(250, 200, 80, 30);
        frame.add(jb2);

        jb3 = new JRadioButton("Other");
        jb3.setBounds(340, 200, 90, 30);
        frame.add(jb3);

        ButtonGroup bg = new ButtonGroup();
        bg.add(jb1);
        bg.add(jb2);
        bg.add(jb3);

        l4 = new JLabel("Blood group:");
        l4.setBounds(50, 250, 150, 30);
        frame.add(l4);

        String[] str = {"Select an option", "A+", "O-", "O+", "AB+", "B+", "B-"};
        j1 = new JComboBox<>(str);
        j1.setBounds(180, 250, 200, 30);
        frame.add(j1);

        jc = new JCheckBox("I accept data submission:");
        jc.setBounds(50, 300, 200, 30);
        frame.add(jc);
        jc.addActionListener(this);

        btn = new JButton("Submit");
        btn.setBounds(250, 350, 100, 30);
        btn.setEnabled(false);
        frame.add(btn);
        btn.addActionListener(this);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new formformate();
        // Scanner S=new Scanner(System.in);
        //         System.out.println("enter the uerid whose data to be updated:");
        //         uid=S.next();

                // System.out.println("enter the name that ");
                //  n =S.next();
                //  System.out.println("enter the RollNO");
                //  uid=S.next();
                //  System.out.println("enter the email");
                //  E=S.next();
                //  System.out.println("enter the gender");
                //  gen=S.next();
                
                //  System.out.println("enter the blood group:");
                //  blod=S.next();

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jc) {
            btn.setEnabled(jc.isSelected());
        } else {
            String gender = "";
            if (jb1.isSelected()) gender = "Male";
            else if (jb2.isSelected()) gender = "Female";
            else if (jb3.isSelected()) gender = "Other";

            String name = tf1.getText();
            String crn = tf2.getText();
            String email = tf5.getText();
            String bloodGroup = (String) j1.getSelectedItem();

            Scanner S= new Scanner(System.in);
            
            System.out.println("enter the uerid whose data to be updated:");
                uid=S.nextLine();

            if(uid.equals(crn)){
           System.out.println("enter the name that ");
                 n =S.next();
                 System.out.println("enter the RollNO");
                 uid=S.next();
                 System.out.println("enter the email");
                 E=S.next();
                 System.out.println("enter the gender");
                 gen=S.next();
                
                 System.out.println("enter the blood group:");
                 blod=S.next();
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb", // your DB name
                    "root",                                 // your DB username
                    "anita346"                              // your DB password
                );
               
                // Scanner S=new Scanner(System.in);
                // System.out.println("enter the name that ");
                //  String n =S.next();
                //  System.out.println("enter the RollNO");
                //  String Roll=S.next();
                //  System.out.println("enter the email");
                //  String E=S.next();
                //  System.out.println("enter the gender");
                //  String gen=S.next();
                //  System.out.println("enter the blood group:");
                //  String blod=S.next();


                


                
            String query = "UPDATE student_form SET name = ?, email = ?, gender = ?, blood_group = ? WHERE crn = ?";
                //String query = "INSERT INTO student_form (name, crn, email, gender, blood_group) VALUES (?, ?, ?, ?, ?)";
                // PreparedStatement stmt = conn.prepareStatement(query);
                // stmt.setString(1, name);
                // stmt.setString(2, crn);
                // stmt.setString(3, email);
                // stmt.setString(4, gender);
                // stmt.setString(5, bloodGroup);
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setString(1, n);
                stmt.setString(2, uid);
                stmt.setString(3, E);
                stmt.setString(4, gen);
                stmt.setString(5, blod);

                stmt.executeUpdate();
                conn.close();

                JOptionPane.showMessageDialog(
                    frame,
                    "Data inserted updated sussecfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                    frame,
                    "Error inserting data: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
            }else{
                System.out.println("Out of if");
            }
        }
    }
}

