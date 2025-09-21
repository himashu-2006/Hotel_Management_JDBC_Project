package hotel.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

import javax.swing.*;
import net.proteanit.sql.*;

public class ManagerInfo extends JFrame implements ActionListener {
	JTable table;
	JButton back;
	 ManagerInfo(){
		
		getContentPane().setBackground(Color.WHITE);
		setLayout(null);
	
		JLabel l1 = new JLabel("Name");
		l1.setBounds(40,10,100,20);
		add(l1);
		
		JLabel l2= new JLabel("Age");
		l2.setBounds(140,10,100,20);
		add(l2);
		
		JLabel l3= new JLabel("Gender");
		l3.setBounds(220,10,100,20);
		add(l3);
		
		JLabel l4= new JLabel("Job");
		l4.setBounds(320,10,100,20);
		add(l4); 
		
		JLabel l5= new JLabel("Sallery");
		l5.setBounds(420,10,100,20);
		add(l5);
		
		JLabel l6= new JLabel("Phone");
		l6.setBounds(520,10,100,20);
		add(l6);
		
		JLabel l7= new JLabel("Email");
		l7.setBounds(620,10,100,20);
		add(l7);
		
		JLabel l8= new JLabel("Aadhar");
		l8.setBounds(720,10,100,20);
		add(l8);
	
	

	table = new JTable();
	JScrollPane sp = new JScrollPane(table);
	table.setBounds(0,40,800,350);
	add(table);
	
	try {
		Conn c = new Conn();
		ResultSet rs = c.s.executeQuery("select * from employee where job = 'Manager'");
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
		new  ManagerInfo();
	
	
	
	}
	
}
