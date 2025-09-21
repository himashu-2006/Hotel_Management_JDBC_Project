package hotel.management.system;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

public class Login extends JFrame implements ActionListener {

    JTextField username;
    JPasswordField password; 
    JButton login, cancel, register;

  
   public Login() {
        this("");
    }

    Login(String prefillUsername) {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel user = new JLabel("Username");
        user.setBounds(40, 20, 100, 30);
        add(user);

        username = new JTextField(prefillUsername);
        username.setBounds(150, 20, 120, 25);
        add(username);

        JLabel pass = new JLabel("Password");
        pass.setBounds(40, 70, 100, 30);
        add(pass);

        password = new JPasswordField();
        password.setBounds(150, 70, 120, 25);
        add(password);

        login = new JButton("Login");
        login.setBounds(40, 150, 120, 25);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

        cancel = new JButton("Cancel");
        cancel.setBounds(180, 150, 120, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        register = new JButton("Register");
        register.setBounds(110, 185, 120, 25);
        register.setBackground(Color.BLACK);
        register.setForeground(Color.WHITE);
        register.addActionListener(this);
        add(register);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(310, 5, 200, 200);
        add(image);

        setBounds(500, 200, 500, 300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == login) {
            String userText = username.getText().trim();
            String passText = new String(password.getPassword()).trim();

            try {
                Conn c = new Conn();
                String query = "SELECT * FROM login WHERE username = ? AND password = ?";
                PreparedStatement pstmt = c.c.prepareStatement(query);
                pstmt.setString(1, userText);
                pstmt.setString(2, passText);

                ResultSet rs = pstmt.executeQuery();

                if(rs.next()) {
                    JOptionPane.showMessageDialog(null, "Login successful! Welcome " + rs.getString("name"));
                    setVisible(false);
                    new Dashboard();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                }
            } catch(Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == cancel) {
            setVisible(false);
        } else if (ae.getSource() == register) {
            setVisible(false);
            new RegisterUser();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
