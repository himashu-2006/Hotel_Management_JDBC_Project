package hotel.management.system;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

public class RegisterUser extends JFrame implements ActionListener {
	JTextField tfname, tfusername;
	JPasswordField tfpassword;
	JButton register, back;

	public RegisterUser() {
		getContentPane().setBackground(Color.WHITE);
		setLayout(null);

		JLabel lblname = new JLabel("Email");
		lblname.setBounds(40, 30, 100, 30);
		add(lblname);
		tfname = new JTextField();
		tfname.setBounds(150, 30, 150, 30);
		add(tfname);

		JLabel lblusername = new JLabel("Username");
		lblusername.setBounds(40, 80, 100, 30);
		add(lblusername);
		tfusername = new JTextField();
		tfusername.setBounds(150, 80, 150, 30);
		add(tfusername);

		JLabel lblpassword = new JLabel("Password");
		lblpassword.setBounds(40, 130, 100, 30);
		add(lblpassword);
		tfpassword = new JPasswordField();
		tfpassword.setBounds(150, 130, 150, 30);
		add(tfpassword);

		register = new JButton("Register");
		register.setBounds(40, 200, 120, 30);
		register.setBackground(Color.BLACK);
		register.setForeground(Color.WHITE);
		register.addActionListener(this);
		add(register);

		back = new JButton("Back");
		back.setBounds(180, 200, 120, 30);
		back.setBackground(Color.BLACK);
		back.setForeground(Color.WHITE);
		back.addActionListener(this);
		add(back);

		setBounds(500, 200, 350, 300);
		setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == register) {
			String name = tfname.getText().trim();
			String username = tfusername.getText().trim();
			String password = new String(tfpassword.getPassword()).trim();

			if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Please fill all fields.");
				return;
			}

			try {
				Conn conn = new Conn();

				// Check if user exists
				String checkQuery = "SELECT * FROM login WHERE username = ?";
				PreparedStatement checkStmt = conn.c.prepareStatement(checkQuery);
				checkStmt.setString(1, username);
				ResultSet rs = checkStmt.executeQuery();

				if (rs.next()) {
					// Update existing user
					String updateQuery = "UPDATE login SET name = ?, password = ? WHERE username = ?";
					PreparedStatement updateStmt = conn.c.prepareStatement(updateQuery);
					updateStmt.setString(1, name);
					updateStmt.setString(2, password);
					updateStmt.setString(3, username);
					updateStmt.executeUpdate();

					JOptionPane.showMessageDialog(null, "User exists. Password updated successfully!");
				} else {
					// Insert new user
					String insertQuery = "INSERT INTO login (name, username, password) VALUES (?, ?, ?)";
					PreparedStatement insertStmt = conn.c.prepareStatement(insertQuery);
					insertStmt.setString(1, name);
					insertStmt.setString(2, username);
					insertStmt.setString(3, password);
					insertStmt.executeUpdate();

					JOptionPane.showMessageDialog(null, "Registration successful!");
				}

				setVisible(false);
				// Open login page with username pre-filled
				new Login(username);

			} catch (Exception ex) {
				ex.printStackTrace();
				JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
			}
		} else if (e.getSource() == back) {
			setVisible(false);
			new Login();
		}
	}

	public static void main(String[] args) {
		new RegisterUser();
	}
}
