package hotel.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.*;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class AddDriver extends JFrame implements ActionListener {

	JButton add, cancel;
	JTextField tfname, tfcompany, tfage,tfmodel,tflocation;
	JComboBox  availblecombo, gendercombo,availibilitycombo;

	AddDriver() {

		getContentPane().setBackground(Color.WHITE);
		setLayout(null);

		JLabel heading = new JLabel("Add Drivers");
		heading.setFont(new Font("Tahoma", Font.BOLD, 15));
		heading.setBounds(150, 10, 200, 20);
		add(heading);

		JLabel lblname = new JLabel("Name");
		lblname.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblname.setBounds(60, 70, 120, 30);
		add(lblname);

		tfname = new JTextField();
		tfname.setBounds(200, 80, 150, 30);
		add(tfname);

		JLabel lblage = new JLabel("Age");
		lblage.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblage.setBounds(60, 110, 120, 30);
		add(lblage);

		tfage = new JTextField();
		tfage.setBounds(200, 110, 150, 30);
		add(tfage);

		JLabel lblgender = new JLabel("Gender");
		lblgender.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblgender.setBounds(60, 150, 120, 30);
		add(lblgender);

		String GenderOptions[] = { "Male", "Female" };
		gendercombo = new JComboBox(GenderOptions);
		gendercombo.setBounds(200, 150, 150, 30);
		gendercombo.setBackground(Color.WHITE);
		add(gendercombo);

		JLabel lblcompany = new JLabel("Car Company");
		lblcompany.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblcompany.setBounds(60, 190, 120, 30);
		add(lblcompany);

		tfcompany = new JTextField();
		tfcompany.setBounds(200, 190, 150, 30);
		add(tfcompany);

		JLabel lblModel = new JLabel("Car Model");
		lblModel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblModel.setBounds(60, 230, 120, 30);
		add(lblModel);

		tfmodel = new JTextField();
		tfmodel.setBounds(200, 230, 150, 30);
		add(tfmodel);
		
		JLabel lblavalable = new JLabel("Availability");
		lblavalable.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblavalable.setBounds(60, 270, 120, 30);
		add(lblavalable);
		
		String driverOptions[] = { "Available", "Busy" };
		availibilitycombo = new JComboBox(driverOptions);
		availibilitycombo.setBounds(200, 270, 150, 30);
		availibilitycombo.setBackground(Color.WHITE);
		add(availibilitycombo);
		
		JLabel lblLocation = new JLabel("Location");
		lblLocation.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblLocation.setBounds(60, 310, 120, 30);
		add(lblLocation);

		tflocation = new JTextField();
		tflocation.setBounds(200, 310, 150, 30);
		add(tflocation);

		add = new JButton("Add Driver");
		add.setBackground(Color.BLACK);
		add.setForeground(Color.WHITE);
		add.setBounds(60, 370, 130, 30);
		add.addActionListener(this);
		add(add);

		cancel = new JButton("Cancel");
		cancel.setBackground(Color.BLACK);
		cancel.setForeground(Color.WHITE);
		cancel.setBounds(220, 370, 130, 30);
		cancel.addActionListener(this);
		add(cancel);

		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/eleven.jpg"));
		Image i2 = i1.getImage().getScaledInstance(400, 400, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);

		image.setBounds(300, 30, 650, 350);
		add(image);

		setBounds(250, 120, 850, 480);
		setVisible(true);

	}

	public void actionPerformed(ActionEvent ae) {

		if (ae.getSource() == add) {

			String name = tfname.getText();
			String age = tfage.getText();
			String gender = (String) gendercombo.getSelectedItem();
			String company = tfcompany.getText();
			String brand = tfmodel.getText();
			String available =(String) 	availibilitycombo.getSelectedItem();
			String location = tflocation.getText();

			if (name.isEmpty() || age.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Please fill all fields");
				return;
			}

			try {
				Conn conn = new Conn();

				String str = "INSERT INTO driver VALUES ('" + name + "', '" + age + "', '" + gender
						+ "', '" + company + "', '" + brand + "','" + available + "','" + location+ "')";

				conn.s.execute(str);
				JOptionPane.showMessageDialog(null, "New Driver Added Successfully");
				setVisible(false);

			} catch (Exception e) {
				e.printStackTrace();

			}

		} else {

			setVisible(false);
		}

	}

	public static void main(String[] args) {
		new AddDriver();

	}

}
