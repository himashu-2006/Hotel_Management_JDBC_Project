package hotel.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.*;

import javax.swing.*;

public class Dashboard  extends JFrame implements ActionListener{
	Dashboard(){
		
		setLayout(null);
		
		setBounds(0,0 ,1290,840);
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/third.jpg"));
		Image i2 = i1.getImage().getScaledInstance(1290, 820, Image.SCALE_DEFAULT);
		
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0,0,1290,820);
		add(image);
		
		JLabel text = new  JLabel("THE TAJ GROUP WELCOMES YOU");
		text.setBounds(400,40,820,30);
		
		image.add(text);
		text.setFont(new Font("Tahoma",Font.PLAIN,35));
		text.setForeground(Color.WHITE);
		
		JMenuBar mb = new JMenuBar();
		mb.setBounds(0, 0,1290,20);
		image.add(mb);
		
		JMenu hotel = new JMenu ("HOTEL MANAGEMENT");
		hotel.setForeground(Color.RED);
		mb.add(hotel);
		
		JMenuItem reception = new JMenuItem ("RECEPTION");
		reception.addActionListener(this);

		hotel.add(reception);
		
		
		JMenu admin = new JMenu ("ADMIN");
		admin.setForeground(Color.BLUE);
		mb.add(admin);
		
		JMenuItem addemployee = new JMenuItem ("ADD EMPLOYEE");
		addemployee.addActionListener(this);
		admin.add(addemployee);
		
		JMenuItem addrooms = new JMenuItem ("ADD ROOMS");
		addrooms.addActionListener(this);
		admin.add(addrooms);
		
		JMenuItem adddrivers = new JMenuItem ("ADD DRIVER");
		adddrivers.addActionListener(this);
		admin.add(adddrivers);
		
		setVisible(true);
		
	}
	
	public void actionPerformed(ActionEvent ae) {
		if(ae.getActionCommand().equals("ADD EMPLOYEE")) {
			new AddEmployee();
		}else if(ae.getActionCommand().equals("ADD ROOMS")) {
			new AddRooms();
		}else if(ae.getActionCommand().equals("ADD DRIVER")) {
			new AddDriver();
		}else if(ae.getActionCommand().equals("RECEPTION")) {
			new Reception();
		}
		
	}
	

	public static void main(String[] args) {
		new  Dashboard ();

	}

	

}
