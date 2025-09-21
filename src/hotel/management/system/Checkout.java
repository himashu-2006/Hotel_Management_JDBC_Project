package hotel.management.system;

import java.sql.ResultSet;
import java.util.Date;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Checkout extends JFrame implements ActionListener {

	Choice ccustomer;
	JLabel lblroom, lblroomnumber, lblcheckin, lblchecktime, lblcheckout, lblcheckouttime;
	JButton Checkout, back;

	Checkout() {

		getContentPane().setBackground(Color.WHITE);
		setLayout(null);

		JLabel text = new JLabel("Checkout");
		text.setBounds(100, 20, 100, 30);
		text.setForeground(Color.BLUE);
		text.setFont(new Font("Tahoma", Font.PLAIN, 20));
		add(text);

		JLabel lblid = new JLabel("Customer id");
		lblid.setBounds(30, 80, 100, 30);
		add(lblid);

		ccustomer = new Choice();
		ccustomer.setBounds(180, 80, 150, 30);
		add(ccustomer);



		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/tick.png"));
		Image i2 = i1.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel tick = new JLabel(i3);
		tick.setBounds(290, 80, 110, 20);
		add(tick);

		lblroom = new JLabel("Room Number");
		lblroom.setBounds(30, 130, 100, 30);
		add(lblroom);

		lblroomnumber = new JLabel();
		lblroomnumber.setBounds(180, 130, 100, 30);
		add(lblroomnumber);

		lblcheckin = new JLabel("Check In Time");
		lblcheckin.setBounds(30, 180, 100, 30);
		add(lblcheckin);

		lblchecktime = new JLabel();
		lblchecktime.setBounds(180, 180, 100, 30);
		add(lblchecktime);

		lblcheckout = new JLabel("Checkout Time");
		lblcheckout.setBounds(30, 230, 100, 30);
		add(lblcheckout);

		Date date = new Date();

		lblcheckouttime = new JLabel("" + date);
		lblcheckouttime.setBounds(180, 230, 120, 30);
		add(lblcheckouttime);

		Checkout = new JButton("Checkout");
		Checkout.setBackground(Color.BLACK);
		Checkout.setForeground(Color.WHITE);
		Checkout.setBounds(30, 300, 150, 30);
		Checkout.addActionListener(this);
		add(Checkout);

		back = new JButton("Back");
		back.setBackground(Color.BLACK);
		back.setForeground(Color.WHITE);
		back.setBounds(200, 300, 150, 30);
		back.addActionListener(this);
		add(back);
		
		try {

			Conn c = new Conn();
			ResultSet rs = c.s.executeQuery("select * from customer");
			while (rs.next()) {
				ccustomer.add(rs.getString("number"));
				lblroomnumber.setText(rs.getString("room"));
				lblchecktime.setText(rs.getString("checkintime"));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/sixth.jpg"));
		Image i5 = i4.getImage().getScaledInstance(400, 300, Image.SCALE_DEFAULT);
		ImageIcon i6 = new ImageIcon(i5);
		JLabel image = new JLabel(i6);
		image.setBounds(370, 50, 400, 270);
		add(image);

		setBounds(300, 200, 820, 400);
		setVisible(true);

	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == Checkout) {
			String query1 = "delete from customer where number = '" + ccustomer.getSelectedItem() + "'";
			String query2 = "update room set availablity = 'Available'where roomnumber ='" + lblroomnumber.getText()
					+ "'";

			try {

				Conn c = new Conn();
				c.s.executeUpdate(query1);
				c.s.executeUpdate(query2);

				JOptionPane.showMessageDialog(null, "Checkout done");
				setVisible(false);
				new Reception();

			} catch (Exception e) {
				e.printStackTrace();
			}

		} else {

			setVisible(false);
			new Reception();
		}

	}

	public static void main(String[] args) {
		new Checkout();

	}

}
