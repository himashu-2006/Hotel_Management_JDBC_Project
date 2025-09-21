package hotel.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

import javax.swing.*;
import net.proteanit.sql.*;

public class Pickup extends JFrame implements ActionListener {
	JTable table;
	JButton back ,submit;
	Choice typeofcar;
	JCheckBox available;
	
	Pickup(){
		
		getContentPane().setBackground(Color.WHITE);
		setLayout(null);
		
		
	JLabel text = new JLabel("PickUp Service");
	text.setFont(new Font("Tahoma",Font.PLAIN,20));
	text.setBounds(400,30,200,30);
	
	JLabel lblbed = new JLabel("Type Of Car");
	lblbed.setBounds(50,100,100,20);
	add(lblbed);
	
	typeofcar = new Choice();
	typeofcar.setBounds(150,100,200,25);
	add(typeofcar);
	
	try {
		Conn c = new Conn();
		
		ResultSet rs = c.s.executeQuery("select * from driver");
		while(rs.next()) {
			typeofcar.add(rs.getString("brand"));
		}
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	
	

	
	JLabel l1 = new JLabel("Name ");
	l1.setBounds(40,170,100,20);
	add(l1);
	
	JLabel l2= new JLabel("Age");
	l2.setBounds(170,170,100,20);
	add(l2);
	
	JLabel l3= new JLabel("Gender");
	l3.setBounds(310,170,100,20);
	add(l3);
	
	JLabel l4= new JLabel("Company");
	l4.setBounds(440,170,100,20);
	add(l4); 
	
	JLabel l5= new JLabel("Brand");
	l5.setBounds(580,170,100,20);
	add(l5); 
	
	JLabel l6= new JLabel("Availbility");
	l6.setBounds(690,170,100,20);
	add(l6);
	
	JLabel l7= new JLabel("Location");
	l7.setBounds(810,170,100,20);
	add(l7);
	
	
	
	table = new JTable();
	table.setBounds(0,200,930,200);
	add(table);
	
	try {
		Conn c = new Conn();
		ResultSet rs = c.s.executeQuery("select * from driver");
		table.setModel(DbUtils.resultSetToTableModel(rs));
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	
	submit = new JButton("Submit");
    submit.setBackground(Color.BLACK);
    submit.setForeground(Color.WHITE);
    submit.addActionListener(this);
    submit.setBounds(300,440,120,30);
	add(submit);
	
	back = new JButton("Back");
	back.setBackground(Color.BLACK);
	back.setForeground(Color.WHITE);
	back.addActionListener(this);
	back.setBounds(500,440,120,30);
	add(back);
	
   
	
	setBounds(150,120,940,550);
	setVisible(true);
	}
	
public void actionPerformed(ActionEvent ae) {
	
	if(ae.getSource()==submit) {
		
		try {
			String query ="select * from driver where brand='"+typeofcar.getSelectedItem()+"'";
			
			Conn conn = new Conn();
			ResultSet rs;
				
			 rs = conn.s.executeQuery(query);
			 table.setModel(DbUtils.resultSetToTableModel(rs));
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
			
			
			
		}
		
		
	}else {
		
	setVisible(false);
	new Reception();
	}
	
	
	}



	public static void main(String[] args) {
		new Pickup();
	
	
	
	}
	
}

