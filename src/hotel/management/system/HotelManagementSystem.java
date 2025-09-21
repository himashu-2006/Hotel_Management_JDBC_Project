package hotel.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public  class HotelManagementSystem extends JFrame implements ActionListener{

	HotelManagementSystem() {

		setSize(1180, 520);
		setLocation(80, 80);
		setLayout(null);

		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/first.jpg"));
		JLabel image = new JLabel(i1);
		image.setBounds(0, 0, 1180, 520);
		add(image);

		JLabel text = new JLabel("HOTEL MANAGEMENT SYSTEM");
		text.setBounds(20, 380, 1000, 60);
		text.setForeground(Color.WHITE);
		text.setFont(new Font("serif", Font.PLAIN, 40));
		image.add(text);

		JButton next = new JButton("Next");
		next.setBounds(970, 420, 150, 50);
		next.setBackground(Color.WHITE);
		next.setForeground(Color.MAGENTA);
		next.addActionListener(this);
		
		next.setFont(new Font("serif", Font.PLAIN, 17));
		image.add(next);

		add(image);
		setVisible(true);

		while (true) {
			text.setVisible(false);
			{
				try {
					Thread.sleep(500);
				} catch (Exception e) {
					e.printStackTrace();
				}
				text.setVisible(true);
				
				try {
					Thread.sleep(500);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

	}
//	 public void actionPerformed(ActionEvent ae) {
//	        setVisible(false);
//	        new RegisterUser(); // <-- Go to Register Page first
//	    }
	public void actionPerformed(ActionEvent ae) {
		setVisible(false);
		new Login();
	}

	public static void main(String[] args) {
		new HotelManagementSystem();

	}

}
