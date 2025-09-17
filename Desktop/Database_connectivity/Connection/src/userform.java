import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class userform implements ActionListener {

    JFrame frame;
    JLabel l1,l2,l3,l4,l5;
    JTextField tf1,tf2;
    JComboBox cb;
    JRadioButton rb1,rb2,rb3;
    ButtonGroup bg;
    JButton btn;

    public userform(){
        frame = new JFrame();
        l1 = new JLabel("name:");
        frame.add(l1);
        tf1 = new JTextField();
        frame.add(tf1);
        l2 = new JLabel("CRN:");
        frame.add(l2);
        tf2 = new JTextField();
        frame.add(tf2);
        l3 = new JLabel("gender:");
        frame.add(l3);
        rb1 = new JRadioButton("male");
        frame.add(rb1);
        rb2 = new JRadioButton("female");
        frame.add(rb2);
        rb3 = new JRadioButton("other");
        frame.add(rb3);
        bg = new ButtonGroup();
        bg.add(rb1);
        bg.add(rb2);
        bg.add(rb3);

        l4 = new JLabel("course:");
        frame.add(l4);
        String s[] = {"select an option", "DSA", "math", "java"};
        cb = new JComboBox<>(s);
        frame.add(cb);
        btn = new JButton(" display");
        frame.add(btn);
        btn.addActionListener(this);
        l5 = new JLabel();
        frame.add(l5);
        frame.setSize(300,300);
        frame.setLayout(new GridLayout(6, 2, 10, 10));  
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new userform();    
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = tf1.getText();
        String crn = tf2.getText();
        String gender = " ";
        if(rb1.isSelected())
            gender = "male";
        if(rb2.isSelected())
            gender = "female";
        if(rb3.isSelected())
            gender = "other";
        String course = (String) cb.getSelectedItem();

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/fourth", "root", "anita346");
            String sql = "Insert into info (name,CRN,gender,course) values(?,?,?,?) ";
            PreparedStatement smt = conn.prepareStatement(sql);
            smt.setString(1, name);
            smt.setString(2, crn);
            smt.setString(3, gender);
            smt.setString(4, course);
            smt.executeUpdate();
            conn.close();
            JOptionPane.showMessageDialog(frame, "data inser suceesfully", "suceess", JOptionPane.INFORMATION_MESSAGE);
        } catch(Exception exception){
            exception.getStackTrace();
            JOptionPane.showMessageDialog(frame, "Error: " + exception.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }
}
