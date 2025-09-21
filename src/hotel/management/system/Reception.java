package hotel.management.system;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Reception extends JFrame implements ActionListener {
	
	JButton  newCustomer ,rooms,department , allemployee, roomstatus, Managerinfo,customerinfo,Searchroom, status,pickservice,checkout ,logout;
	
	Reception(){
		
	getContentPane().setBackground(Color.WHITE);
	setLayout(null);
    newCustomer = new 	JButton("New Costomer Form");
	newCustomer.setBounds(10,30,200,30);
	newCustomer.setBackground(Color.BLACK);
	newCustomer.setForeground(Color.WHITE);
	newCustomer.addActionListener(this);
	add(newCustomer);
	
	rooms = new 	JButton("Rooms");
	rooms.setBounds(10,70,200,30);
	rooms.setBackground(Color.BLACK);
	rooms.setForeground(Color.WHITE);
	rooms.addActionListener(this);
	add(rooms);
	
	department = new 	JButton("Department");
	department.setBounds(10,110,200,30);
	department.setBackground(Color.BLACK);
	department.setForeground(Color.WHITE);
	department.addActionListener(this);
	add(department);
	
	 allemployee = new 	JButton("All Employees");
	allemployee.setBounds(10,150,200,30);
	allemployee.setBackground(Color.BLACK);
	allemployee.setForeground(Color.WHITE);
	 allemployee.addActionListener(this);
	
	add(allemployee);
	
	 customerinfo = new 	JButton("Customer Info");
	customerinfo.setBounds(10,190,200,30);
	customerinfo.setBackground(Color.BLACK);
    customerinfo.setForeground(Color.WHITE);
    customerinfo.addActionListener(this);
	add(customerinfo);
	
	Managerinfo = new 	JButton("Manager Info");
	Managerinfo.setBounds(10,230,200,30);
	Managerinfo.setBackground(Color.BLACK);
	Managerinfo.setForeground(Color.WHITE);
	Managerinfo.addActionListener(this);
	add(Managerinfo);
	
	 checkout = new 	JButton("Checkout");
     checkout.setBounds(10,270,200,30);
     checkout.setBackground(Color.BLACK);
     checkout.setForeground(Color.WHITE);
     checkout.addActionListener(this);
	 add(checkout);
	 
	 status = new 	JButton("Updated Status");
	 status.setBounds(10,310,200,30);
	 status.setBackground(Color.BLACK);
	 status.setForeground(Color.WHITE);
	 status.addActionListener(this);
	 add(status);
	 
	  roomstatus = new 	JButton("Updated Room Status");
	 roomstatus.setBounds(10,350,200,30);
	 roomstatus.setBackground(Color.BLACK);
	 roomstatus.setForeground(Color.WHITE);
	 roomstatus.addActionListener(this);
	 add(roomstatus);
	 
	  pickservice = new 	JButton("Pickup Service");
	 pickservice.setBounds(10,390,200,30);
	 pickservice.setBackground(Color.BLACK);
	 pickservice.setForeground(Color.WHITE);
	 pickservice.addActionListener(this);
	 add(pickservice);
	 
	 Searchroom = new 	JButton("Search Room");
	 Searchroom.setBounds(10,430,200,30);
	 Searchroom.setBackground(Color.BLACK);
	 Searchroom.setForeground(Color.WHITE);
	 Searchroom.addActionListener(this);
	 add(Searchroom);
	 
	 logout = new 	JButton("Logout");
	 logout.setBounds(10,470,200,30);
	 logout.setBackground(Color.BLACK);
	 logout.setForeground(Color.WHITE);
	 logout.addActionListener(this);
	 add(logout);
	 
	 ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fourth.jpg"));
//		Image i2 = i1.getImage().getScaledInstance(400, 400, Image.SCALE_DEFAULT);
//		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i1);

		image.setBounds(260, 30, 500,450);
		add(image);
	
	
	
	setBounds(330,130,800,550);
	setVisible(true);
	
	
	
	}
	
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource()== newCustomer) {
			setVisible(false);
			new AddCustomer();
			
		}else if(ae.getSource()==rooms) {
			setVisible(false);
			new Room();
			
		}else if(ae.getSource()==department) {
			setVisible(false);
			new Department();
			
		}else if(ae.getSource()==allemployee) {
			setVisible(false);
			new EmployeeInfo();
		}else if(ae.getSource()==Managerinfo) {
			setVisible(false);
			new ManagerInfo();
		}else if(ae.getSource()==customerinfo) {
			setVisible(false);
			new CustomerInfo();
		
	}else if(ae.getSource()==Searchroom) {
		setVisible(false);
		new SearchRoom();
	}else if(ae.getSource()==status) {
		setVisible(false);
		new UpdateCheck();
	
	}else if(ae.getSource()==roomstatus) {
		setVisible(false);
		new UpdateRoom();
	
	}else if(ae.getSource()== pickservice) {
		setVisible(false);
		new Pickup();
	
	}else if(ae.getSource()== checkout) {
		setVisible(false);
		new Checkout();
		
	}else if(ae.getSource()== logout) {
		setVisible(false);
		System.exit(0);
	}
	 }

	
	
	public static void main(String[] args) {
		new Reception();
		
		
	}




}
