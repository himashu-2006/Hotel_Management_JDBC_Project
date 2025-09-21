package hotel.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

import javax.swing.*;
import net.proteanit.sql.*;

public class CustomerInfo extends JFrame implements ActionListener {
	JTable table;
	JButton back;
	CustomerInfo(){
		
		getContentPane().setBackground(Color.WHITE);
		setLayout(null);
	
		JLabel l1 = new JLabel("Document Type");
		l1.setBounds(10,10,100,20);
		add(l1);
		
		JLabel l2= new JLabel("Number");
		l2.setBounds(140,10,100,20);
		add(l2);
		
		JLabel l3= new JLabel("Name");
		l3.setBounds(220,10,100,20);
		add(l3);
		
		JLabel l4= new JLabel("Gender");
		l4.setBounds(310,10,100,20);
		add(l4); 
		
		JLabel l5= new JLabel("Country");
		l5.setBounds(410,10,100,20);
		add(l5);
		
		JLabel l6= new JLabel("Room Number");
		l6.setBounds(500,10,100,20);
		add(l6);
		
		JLabel l7= new JLabel("Date");
		l7.setBounds(620,10,100,20);
		add(l7);
		
		JLabel l8= new JLabel("Deposite");
		l8.setBounds(710,10,100,20);
		add(l8);
	
	

	table = new JTable();
	JScrollPane sp = new JScrollPane(table);
	table.setBounds(0,40,800,350);
	add(table);
	
	try {
		Conn c = new Conn();
		ResultSet rs = c.s.executeQuery("select * from customer");
		table.setModel(DbUtils.resultSetToTableModel(rs));
		
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	
	back = new JButton("Back");
	back.setBackground(Color.BLACK);
	back.setForeground(Color.WHITE);
	back.addActionListener(this);
	back.setBounds(360,450,120,30);
	add(back);
	
	
	setBounds(150,120,810,550);
	setVisible(true);
	}
	
public void actionPerformed(ActionEvent e) {
		
	setVisible(false);
	new Reception();
	
	}



	public static void main(String[] args) {
		new  CustomerInfo();
	
	
	
	}
	
}
