package hotel.management.system;

import java.awt.*;

import javax.swing.*;
import java.awt.event.*;

public  class AddRooms extends JFrame implements ActionListener {
	
	JButton add,cancel;
	JTextField tfroom,tfprice;
	JComboBox typecombo,availblecombo,cleancombo;

	AddRooms() {

		getContentPane().setBackground(Color.WHITE);
		setLayout(null);

		JLabel heading = new JLabel("Add Rooms");
		heading.setFont(new Font("Tahoma", Font.BOLD, 15));
		heading.setBounds(150, 20, 200, 20);
		add(heading);

		JLabel lblroomno = new JLabel("Room Number");
		lblroomno.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblroomno.setBounds(60, 80, 120, 30);
		add(lblroomno);

		 tfroom = new JTextField();
		tfroom.setBounds(200, 80, 150, 30);
		add(tfroom);

		JLabel lblavailable = new JLabel("Available");
		lblavailable.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblavailable.setBounds(60, 130, 120, 30);
		add(lblavailable);

		String availableOptions[] = { "Available", "Occupied" };
		availblecombo = new JComboBox(availableOptions);
		availblecombo.setBounds(200, 130, 150, 30);
		availblecombo.setBackground(Color.WHITE);
		add(availblecombo);

		JLabel lblcleanig = new JLabel("Cleaning Status");
		lblcleanig.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblcleanig.setBounds(60, 180, 120, 30);
		add(lblcleanig);

		String CleaningOptions[] = { "Cleaned", "Dirty" };
		cleancombo = new JComboBox(CleaningOptions);
		cleancombo.setBounds(200, 180, 150, 30);
		cleancombo.setBackground(Color.WHITE);
		add(cleancombo);

		JLabel lblprice = new JLabel("Price");
		lblprice.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblprice.setBounds(60, 230, 120, 30);
		add(lblprice);

		tfprice = new JTextField();
		tfprice.setBounds(200, 230, 150, 30);
		add(tfprice);

		JLabel lblType = new JLabel("Bed Type");
		lblType.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblType.setBounds(60, 280, 120, 30);
		add(lblType);

		String typeOptions[] = { "Single Bed", "Double Bed" };
		 typecombo = new JComboBox(typeOptions);
		typecombo.setBounds(200, 280, 150, 30);
		typecombo.setBackground(Color.WHITE);
		add(typecombo);

		 add = new JButton("Add Room");
		add.setBackground(Color.BLACK);
		add.setForeground(Color.WHITE);
		add.setBounds(60, 350, 130, 30);
		add.addActionListener(this);
		add(add);

		 cancel = new JButton("Cancel");
		cancel.setBackground(Color.BLACK);
		cancel.setForeground(Color.WHITE);
		cancel.setBounds(220, 350, 130, 30);
		cancel.addActionListener(this);
		add(cancel);

		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/twelve.jpg"));
		Image i2 = i1.getImage().getScaledInstance(450, 450, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);

		image.setBounds(380, 30, 400, 350);
		add(image);

		setBounds(280, 120, 820, 480);
		setVisible(true);

	}

	public void actionPerformed(ActionEvent ae) {
	if(ae.getSource()==add) {
		String roomnumber = tfroom.getText();
		String availability = (String) availblecombo.getSelectedItem();
		String status = (String) cleancombo.getSelectedItem();
		String price= tfprice.getText();
		String type = (String) typecombo.getSelectedItem();
		
		if (roomnumber.isEmpty() || price.isEmpty()) {
		    JOptionPane.showMessageDialog(null, "Please fill all fields");
		    return;
		}
		
		try {
			Conn conn = new Conn();
//			String str = "insert into into room values('"+roomnumber+"','"+availability+"',"
//					+ "'"+status+"','"+price+"','"+type+"')";
			String str = "INSERT INTO room VALUES ('" + roomnumber + "', '" + availability + "', '" + status + "', '" + price + "', '" + type + "')";

			conn.s.execute(str);
			JOptionPane.showMessageDialog(null, "New Room Added Successfully");
			setVisible(false);
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		
		
		
		
	}else {
		
		setVisible(false);
	}
		
	}

	
	
	public static void main(String[] args) {
		new AddRooms();

	}



	

}
