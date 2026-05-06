package BankingManagementSystem;
import java.sql.*;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


import javax.swing.SwingConstants;



import java.awt.Font;
import java.awt.Image;

import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JPasswordField;
import java.awt.Toolkit;

public class Login {
	
	private JFrame frame;
	private JTextField txtemail;
	
	String email;
    long account_number;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		
		
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {

					Login window = new Login();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	Connection con;
	PreparedStatement pst;
	PreparedStatement pst1;
	PreparedStatement pst2;
	
	/**
	 * Create the application.
	 * @throws SQLException 
	 */
	public Login() throws SQLException {
		initialize();
		con=Database.dbConnector();
//		connect();
		
		
	}
	
	/**
	 * Initialize the contents of the frame.
	 * @throws SQLException 
	 */
	Account_det acc_det =new Account_det();
	private JPasswordField passwordField;
	
	private void initialize() {
		frame = new JFrame();
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\LENOVO\\Desktop\\BankApp\\Banking-Management-System\\img\\bank.png"));
		frame.setBounds(600, 300, 745, 416);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setBackground(new Color(102, 204, 204));
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("User Email");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.setBounds(328, 75, 101, 29);
		frame.getContentPane().add(lblNewLabel);
		lblNewLabel.setHorizontalAlignment(SwingConstants.LEFT);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_1.setBounds(328, 138, 101, 17);
		frame.getContentPane().add(lblNewLabel_1);
		
		txtemail = new JTextField();
		txtemail.setBounds(454, 77, 181, 29);
		frame.getContentPane().add(txtemail);
		txtemail.setColumns(10);
		
		JButton btnLogin = new JButton("Login");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String email,password;
				email=txtemail.getText();
				password=passwordField.getText();
				int id;
				String date;
				double debit;
				double credit;
				String desc;
				try {
					String query="Select * from user where email=? and password=?";
					String query1="Select account_number,balance from accounts where email=?";
					String query2="Select * from transactions where account_no=?";
					
					pst=con.prepareStatement(query);
					pst1=con.prepareStatement(query1);
					pst2=con.prepareStatement(query2);
					pst.setString(1, email);
					pst.setString(2, password);
					pst1.setString(1, email);
					ResultSet rs= pst.executeQuery();
					ResultSet rs1=pst1.executeQuery();
					

					if (rs.next()){
						String name=rs.getString("full_name");
						
						JOptionPane.showMessageDialog(null,"Logged in Succesfully");
						if (rs1.next());
							String acc_no=rs1.getString("account_number");
							double bal=rs1.getDouble("balance");
							pst2.setString(1, acc_no);
							ResultSet rs2=pst2.executeQuery();
							while(rs2.next()) {
								acc_det.AddRowtoTable(new Object[] {
										id= rs2.getInt("ID"),
										date=rs2.getString("tr_date"),
										debit=rs2.getDouble("debit"),
										credit=rs2.getDouble("credit"),
										desc=rs2.getString("details")
										
									});
							}
							
								if (rs2.next());
									
									
									frame.dispose();
									acc_det.setVisible(true);
									acc_det.txtemail.setText(email);
									acc_det.txtaccno.setText(acc_no);
									acc_det.lblWelcome.setText("Welcome " +name);
									acc_det.txtbal.setText(String.valueOf(bal));
								
							
					}else {
						JOptionPane.showMessageDialog(null, "Incorrect credentials or Account Does'nt exists");
					}
										
					rs.close();
					pst.close();
					
					
					
			}catch(Exception msg){
				JOptionPane.showMessageDialog(null,msg);
				};
			}
		});
		btnLogin.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnLogin.setBounds(454, 211, 89, 23);
		frame.getContentPane().add(btnLogin);
		
		JButton btncancel = new JButton("Cancel");
		btncancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.dispose();
			}
		});
		btncancel.setFont(new Font("Tahoma", Font.BOLD, 14));
		btncancel.setBounds(571, 213, 89, 23);
		frame.getContentPane().add(btncancel);
		
		JButton btnNewButton = new JButton("Click to Open New Account");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.dispose();
				Create_Account createAccount;
				try {
					createAccount = new Create_Account();
					createAccount.setVisible(true);
				} catch (SQLException e1) {
					
					e1.printStackTrace();
				}
				
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnNewButton.setForeground(new Color(138, 43, 226));
		btnNewButton.setBackground(new Color(255, 182, 193));
		btnNewButton.setBounds(454, 326, 206, 23);
		frame.getContentPane().add(btnNewButton);
		
		JLabel lblimage = new JLabel("New label");
		lblimage.setBounds(10, 22, 282, 344);
		Image img=(new ImageIcon(this.getClass().getResource("/welcome.png")).getImage());
		Image resizeimg =img.getScaledInstance(lblimage.getWidth(), lblimage.getHeight(), img.SCALE_SMOOTH);
		lblimage.setIcon(new ImageIcon(resizeimg));
		frame.getContentPane().add(lblimage);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(454, 134, 178, 29);
		frame.getContentPane().add(passwordField);
	}

	public void setVisible(boolean b) {
		b=true;
		
	}
}
