package BankingManagementSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;


import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.Frame;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;

public class Create_Account extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtname;
	private JTextField txtemail;
	private JTextField txtpassword;
	
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Create_Account frame = new Create_Account();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	private long generateAccountNumber() {
        try {
            Statement statement = con.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT account_number from Accounts ORDER BY account_number DESC LIMIT 1");
            if (resultSet.next()) {
                long last_account_number = resultSet.getLong("account_number");
                return last_account_number+1;
            } else {
                return 12340100;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return 12340100;
    }
	Connection con=null;
	private JTextField txtbal;
	private JTextField txtpin;
	/**
	 * Create the frame.
	 * @throws SQLException 
	 */
	
	public Create_Account() throws SQLException {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\LENOVO\\Desktop\\BankApp\\Banking-Management-System\\img\\bank.png"));
		con=Database.dbConnector();
		setTitle("Create New Account");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(600, 300, 593, 403);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Name");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel.setBounds(33, 41, 111, 21);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Email");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_1.setBounds(33, 87, 46, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Password");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_2.setBounds(33, 135, 75, 14);
		contentPane.add(lblNewLabel_2);
		
		txtname = new JTextField();
		txtname.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtname.setBounds(118, 32, 208, 40);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		txtemail = new JTextField();
		txtemail.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtemail.setBounds(118, 75, 208, 40);
		contentPane.add(txtemail);
		txtemail.setColumns(10);
		
		txtpassword = new JTextField();
		txtpassword.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpassword.setBounds(118, 123, 208, 40);
		contentPane.add(txtpassword);
		txtpassword.setColumns(10);
		
		JButton btnNewButton = new JButton("Create Account");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name = null,email=null,password=null;
				int pin;
				double bal;
				name=txtname.getText();
				email=txtemail.getText();
				password=txtpassword.getText();
				bal=Double.parseDouble(txtbal.getText());
				pin=Integer.parseInt(txtpin.getText());
				
				try {
					long account_number=generateAccountNumber();
					
					String query="INSERT INTO accounts(account_number,full_name,email,balance,security_pin)VALUES(?,?,?,?,?)";
					String query1="INSERT INTO user (full_name,email,password)VALUES(?,?,?)";
					PreparedStatement pst=con.prepareStatement(query);
					PreparedStatement pst1=con.prepareStatement(query1);
					pst.setLong(1, account_number);
				
					pst.setString(2,name);
					pst.setString(3,email);
					pst.setDouble(4, bal);
					pst.setInt(5, pin);
					pst1.setString(1, name);
					pst1.setString(2, email);
					pst1.setString(3, password);
					
					 int rowsAffected = pst.executeUpdate();
					 pst1.executeUpdate();
					 if (rowsAffected>0) {
						 JOptionPane.showMessageDialog(null,"success"); 
						 
						 pst.close();
						 pst1.close();
					 }
					
				} catch (SQLException e1) {
					e1.printStackTrace();
					
				}
			}
		});
		btnNewButton.setBounds(118, 278, 139, 35);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Close");
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
							
				dispose();
				try {
					Login login=new Login();
					login.setVisible(true);
				} catch (SQLException e1) {
					
					e1.printStackTrace();
				}
				
						}
		});
		btnNewButton_1.setBounds(267, 278, 89, 35);
		contentPane.add(btnNewButton_1);
		
		JLabel lblbal = new JLabel("Balance");
		lblbal.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblbal.setBounds(33, 184, 75, 14);
		contentPane.add(lblbal);
		
		JLabel lblNewLabel_3 = new JLabel("Security Pin");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_3.setBounds(33, 231, 89, 14);
		contentPane.add(lblNewLabel_3);
		
		txtbal = new JTextField();
		txtbal.setBounds(118, 174, 109, 38);
		contentPane.add(txtbal);
		txtbal.setColumns(10);
		
		txtpin = new JTextField();
		txtpin.setBounds(118, 223, 86, 34);
		contentPane.add(txtpin);
		txtpin.setColumns(10);
	}
}
