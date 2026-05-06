package BankingManagementSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.mysql.cj.protocol.Resultset;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.Color;

public class Transfer extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JTextField txtbal;
	private JTextField textField_1;
	public JTextField txtaccno;
	private JComboBox<String> cmbToAccount;
	public JLabel lblname;
	
	/**
	 * Launch the application.
	 */
	
	
	
	
	public static void main(String[] args) {
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				
				try {
					Transfer frame = new Transfer();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	Connection con ;
	PreparedStatement pst;
	PreparedStatement pst1;
	PreparedStatement pst2;
	PreparedStatement pst3;
	private JTextField txtpin;
	
	
	public Transfer() throws SQLException {
		con=Database.dbConnector();
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(600, 320, 508, 364);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(102, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("From account");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel.setBounds(32, 32, 111, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("To Account");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_1.setBounds(32, 118, 111, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Balance");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_2.setBounds(32, 74, 111, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Amount");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_3.setBounds(32, 174, 111, 14);
		contentPane.add(lblNewLabel_3);
		
		txtbal = new JTextField();
		txtbal.setBounds(153, 71, 141, 32);
		contentPane.add(txtbal);
		txtbal.setColumns(10);
		
		cmbToAccount = new JComboBox();
		cmbToAccount.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					

					String query="Select full_name from accounts where account_number=? ";
					pst=con.prepareStatement(query);
					pst.setString(1, (String)cmbToAccount.getSelectedItem());
					ResultSet rs= pst.executeQuery();
					while(rs.next()) {
						lblname.setText(rs.getString("full_name"));
					}
					rs.close();
					pst.close();
					
					
				}catch(Exception msg){
					JOptionPane.showMessageDialog(null,msg);
					};
				
			}
		});
		cmbToAccount.setBounds(153, 114, 141, 32);
		contentPane.add(cmbToAccount);
		
		
		textField_1 = new JTextField();
		textField_1.setBounds(153, 165, 110, 32);
		contentPane.add(textField_1);
		textField_1.setColumns(10);
		
		JButton btnNewButton = new JButton("Transfer");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String accto=(String)cmbToAccount.getSelectedItem();
//				String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
				Date date = new Date();
				java.sql.Date sdate=new java.sql.Date(date.getTime());
				double debit= Double.parseDouble(txtbal.getText());
				double credit=0.00;
				String desc=lblname.getText();
				String ac_no=txtaccno.getText();
				double amt=Double.parseDouble(textField_1.getText());
				String pin=txtpin.getText();
				
				String query="INSERT INTO transactions(tr_date,debit,credit,details,account_no)VALUES(?,?,?,?,?)";
				String query1="UPDATE accounts SET balance = balance + ? where account_number=?" ;
//				
				String query3="UPDATE accounts SET balance=balance -? where account_number=?";
				
				
				
				try {
					 con.setAutoCommit(false);
					PreparedStatement preparedStatement = con.prepareStatement("SELECT * FROM accounts WHERE account_number = ? and security_pin = ? ");
	                preparedStatement.setString(1, ac_no);
	                preparedStatement.setString(2, pin);
	                ResultSet resultSet = preparedStatement.executeQuery();
	                if (resultSet.next()) {
	                	if (amt<debit) {
							pst=con.prepareStatement(query);
							pst.setDate(1, sdate);
							pst.setDouble(2, amt);
							pst.setDouble(3, credit);
							pst.setString(4, "Amount transfered to :"+ desc);
							pst.setString(5, ac_no);
							pst.executeUpdate();
							
								
							pst2=con.prepareStatement(query1);
							pst2.setDouble(1, amt);
							pst2.setString(2, accto);
							pst2.executeUpdate();
							
							pst3=con.prepareStatement(query3);
							pst3.setDouble(1,amt );
							pst3.setString(2, ac_no);
							pst3.executeUpdate();
							con.commit();
							con.setAutoCommit(true);
							JOptionPane.showMessageDialog(null,"Transaction Successful");
						}else
							JOptionPane.showMessageDialog(null,"Insufficient Balance");
	                		
	                		con.setAutoCommit(true);
	                		
	                }else 
	                	JOptionPane.showMessageDialog(null,"Invalid Pin");
	         		
				} catch(Exception msg){
					JOptionPane.showMessageDialog(null,msg);
					};
				
			}
			
		});
		btnNewButton.setBounds(153, 280, 89, 34);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Cancel");
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton_1.setBounds(290, 280, 89, 34);
		contentPane.add(btnNewButton_1);
		
		txtaccno = new JTextField();
		txtaccno.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				fillcomboBox();
			}
		});
		txtaccno.setBounds(153, 26, 141, 31);
		contentPane.add(txtaccno);
		txtaccno.setColumns(10);
		
		lblname = new JLabel("");
		lblname.setBounds(304, 118, 152, 24);
		contentPane.add(lblname);
		
		JLabel lblsecurity = new JLabel("Security PIN");
		lblsecurity.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblsecurity.setBounds(32, 225, 96, 14);
		contentPane.add(lblsecurity);
		
		txtpin = new JTextField();
		txtpin.setBounds(156, 217, 86, 31);
		contentPane.add(txtpin);
		txtpin.setColumns(10);
		
		con.setAutoCommit(true);
	}
	
	public JTextField getAccno() {
		return txtaccno;
	}
	public JLabel getLblname() {
		return lblname;
	}
	public JTextField getTxtbal() {
		return txtbal;
	}
	
	public  void fillcomboBox() {
		
		try {
			
			String accno=txtaccno.getText();
			
			String query="Select account_number,full_name,balance from accounts where account_number!=? ";
			pst=con.prepareStatement(query);
			pst.setString(1, accno);
			ResultSet rs= pst.executeQuery();
			while(rs.next()) {
				
				cmbToAccount.addItem(rs.getString("account_number"));
				
			}
			rs.close();
			pst.close();
			
			
		}catch(Exception msg){
			JOptionPane.showMessageDialog(null,msg);
			};
	}
}
