package hotel.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

import javax.swing.*;

public class AddCustomer extends JFrame implements ActionListener{
	JComboBox comboid;
	JRadioButton rbmale, rbfemale ;
	JButton add , back;
	JTextField tfnumber, tfname, tfcountry, tfallowedroom, tfdeposite;
	Choice croom;
	JLabel checkintime;

	AddCustomer() {

		getContentPane().setBackground(Color.WHITE);
		setLayout(null);

		JLabel text = new JLabel("New Customer Form");
		text.setBounds(100, 20, 300, 30);
		text.setFont(new Font("Raleway", Font.PLAIN, 20));
		add(text);

		JLabel lblid = new JLabel("ID");
		lblid.setBounds(35, 80, 100, 20);
		lblid.setFont(new Font("Raleway", Font.PLAIN, 18));
		add(lblid);

		String options[] = { "Aadhar Card", "Passport", "Driving License", "Voter Id", "Ration Card" };
		comboid = new JComboBox(options);
		comboid.setBounds(250, 80, 150, 25);
		comboid.setBackground(Color.WHITE);
		add(comboid);

		JLabel lblnumber = new JLabel("Number");
		lblnumber.setBounds(35, 120, 100, 20);
		lblnumber.setFont(new Font("Raleway", Font.PLAIN, 18));
		add(lblnumber);

		tfnumber = new JTextField();
		tfnumber.setBounds(250, 120, 150, 25);
		add(tfnumber);

		JLabel lblname = new JLabel("Name");
		lblname.setBounds(35, 160, 100, 20);
		lblname.setFont(new Font("Raleway", Font.PLAIN, 18));
		add(lblname);

		tfname = new JTextField();
		tfname.setBounds(250, 160, 150, 25);
		add(tfname);

		JLabel lblgender = new JLabel("GENDER");
		lblgender.setBounds(35, 200, 150, 25);
		lblgender.setFont(new Font("Tahoma", Font.PLAIN, 17));
		add(lblgender);

		rbmale = new JRadioButton("MALE");
		rbmale.setBounds(250, 200, 70, 30);
		rbmale.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rbmale.setBackground(Color.WHITE);
		add(rbmale);

		rbfemale = new JRadioButton("FEMALE");
		rbfemale.setBounds(330, 200, 80, 30);
		rbfemale.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rbfemale.setBackground(Color.WHITE);
		add(rbfemale);

		ButtonGroup bg = new ButtonGroup();
		bg.add(rbmale);
		bg.add(rbfemale);

		JLabel lblcountry = new JLabel("Country");
		lblcountry.setBounds(35, 240, 100, 20);
		lblcountry.setFont(new Font("Raleway", Font.PLAIN, 18));
		add(lblcountry);

		tfcountry = new JTextField();
		tfcountry.setBounds(250, 240, 150, 25);
		add(tfcountry);

		JLabel lblallowedroom = new JLabel("Room Number");
		lblallowedroom.setBounds(35, 280, 170, 20);
		lblallowedroom.setFont(new Font("Raleway", Font.PLAIN, 18));
		add(lblallowedroom);

		croom = new Choice();
		try {

			Conn conn = new Conn();
			String query = "Select * From room where availablity ='Available'";
			ResultSet rs = conn.s.executeQuery(query);
			while (rs.next()) {
				croom.add(rs.getString("roomnumber"));
			}

		} catch (Exception ae) {

			ae.getStackTrace();
		}
		croom.setBounds(250, 280, 150, 25);
		add(croom);

		JLabel lbltime = new JLabel("Check-In Time");
		lbltime.setBounds(35, 320, 170, 20);
		lbltime.setFont(new Font("Raleway", Font.PLAIN, 18));
		add(lbltime);

		Date date = new Date();
		checkintime = new JLabel("" + date);
		checkintime.setBounds(250, 320, 190, 20);
		checkintime.setFont(new Font("Raleway", Font.PLAIN, 15));
		add(checkintime);

		JLabel lbldeposite = new JLabel("Deposite");
		lbldeposite.setBounds(35, 360, 100, 20);
		lbldeposite.setFont(new Font("Raleway", Font.PLAIN, 18));
		add(lbldeposite);

		tfdeposite = new JTextField();
		tfdeposite.setBounds(250, 360, 150, 25);
		add(tfdeposite);

		add = new JButton("Add Customer");
		add.setBackground(Color.BLACK);
		add.setForeground(Color.WHITE);
		add.setBounds(70, 420, 150, 30);
		add.addActionListener(this);
		add(add);
		
		back = new JButton("Back");
		back.setBackground(Color.BLACK);
		back.setForeground(Color.WHITE);
		back.setBounds(250, 420, 150, 30);
		back.addActionListener(this);
		add(back);
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fifth.png"));
		Image i2 = i1.getImage().getScaledInstance(450, 450, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(460, 30, 370, 500);
		add(image);

		setBounds(250, 130, 880, 540);
		setVisible(true);

	}
     public void actionPerformed(ActionEvent e) {
		if(e.getSource()==add) {
			String id = (String) comboid.getSelectedItem();
			String number = tfnumber.getText();
			String name = tfname.getText();
			String gender = null;
			
			if(rbmale.isSelected()) {
				gender ="Male" ;	
			}else if(rbfemale.isSelected()) {
				gender = "Female";
			}
			
			String country = tfcountry.getText();		
			String room = croom.getSelectedItem();		
			String time = checkintime.getText();
			String deposit = tfdeposite.getText();
		try {
			String query ="insert into customer values('"+id+"','"+number+"','"+name+"','"+gender+"','"+country+"','"+room+"','"+time+"','"+deposit+"')";
			String query2 = "update room set  availablity = 'Occupied' where roomnumber = '"+room+"'";
			
			Conn conn = new Conn();
			conn.s.executeUpdate(query);
			conn.s.executeUpdate(query2);
			
			JOptionPane.showMessageDialog(null, "New Customer Added Succesfully ");
			
			setVisible(false);
			new Reception();
			
		}catch(Exception e1) {
			e1.getStackTrace();
		}
			
			
			
		}else if (e.getSource()==back) {
			setVisible(false);
			new Reception();
		}
		
	}

	public static void main(String[] args) {

		new AddCustomer();

	}


	

}
