package hotel.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

import javax.swing.*;
import net.proteanit.sql.*;

public class SearchRoom extends JFrame implements ActionListener {
	JTable table;
	JButton back ,submit;
	JComboBox bedtype;
	JCheckBox available;
	
	SearchRoom(){
		
		getContentPane().setBackground(Color.WHITE);
		setLayout(null);
		
		
	JLabel text = new JLabel("Search For Room");
	text.setFont(new Font("Tahoma",Font.PLAIN,20));
	text.setBounds(400,30,200,30);
	
	JLabel lblbed = new JLabel("Bed Type");
	lblbed.setBounds(50,100,100,20);
	add(lblbed);
	
	bedtype=new JComboBox(new String[]{"Single Bed","Double Bed"});
	bedtype.setBounds(150,100,150,25);
	bedtype.setBackground(Color.WHITE);
	add(bedtype);
	
	available = new JCheckBox("Only Display Available");
	available.setBounds(650,100,170,25);
	add(available);
	
	
	JLabel l1 = new JLabel("Room Number");
	l1.setBounds(40,170,100,20);
	add(l1);
	
	JLabel l2= new JLabel("Availibility");
	l2.setBounds(220,170,100,20);
	add(l2);
	
	JLabel l3= new JLabel("Cleaning Status");
	l3.setBounds(400,170,100,20);
	add(l3);
	
	JLabel l4= new JLabel("Price");
	l4.setBounds(600,170,100,20);
	add(l4); 
	
	JLabel l5= new JLabel("Bed Type");
	l5.setBounds(790,170,100,20);
	add(l5);
	
	
	
	table = new JTable();
	table.setBounds(0,200,930,200);
	add(table);
	
	try {
		Conn c = new Conn();
		ResultSet rs = c.s.executeQuery("select * from room");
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
			String query1 ="select * from room where bed_type='"+bedtype.getSelectedItem()+"'";
			String query2 = "select * from room where availablity = 'Available'And bed_type ='"+bedtype.getSelectedItem()+"'" ;
			
			Conn conn = new Conn();
			ResultSet rs;
			
			if(available.isSelected()) {
				
			 rs = conn.s.executeQuery(query2);
			 
			}else {
				rs= conn.s.executeQuery(query1);
			}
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
		new SearchRoom();
	
	
	
	}
	
}

