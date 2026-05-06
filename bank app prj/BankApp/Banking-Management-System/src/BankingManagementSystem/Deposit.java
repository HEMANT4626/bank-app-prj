package BankingManagementSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.management.modelmbean.ModelMBean;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;

public class Deposit extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JTextField txtacno;
	public JTextField txtamt;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Deposit frame = new Deposit();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	Account_det acdet=new Account_det();
	/**
	 * Create the frame.
	 */
	public Deposit() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\LENOVO\\Desktop\\BankApp\\Banking-Management-System\\img\\deposit.png"));
		setResizable(false);
		setBackground(new Color(102, 204, 204));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Deposit Cash");
		setBounds(600, 350, 448, 206);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(102, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtacno = new JTextField();
		txtacno.setBounds(348, 11, 86, 20);
		contentPane.add(txtacno);
		txtacno.setColumns(10);
		txtacno.setVisible(false);
		
		JLabel lblNewLabel = new JLabel("Deposit Amt");
		lblNewLabel.setBounds(29, 54, 78, 14);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		contentPane.add(lblNewLabel);
		
		txtamt = new JTextField();
		txtamt.setBounds(119, 48, 86, 28);
		txtamt.setFont(new Font("Tahoma", Font.PLAIN, 12));
		txtamt.setHorizontalAlignment(SwingConstants.RIGHT);
		txtamt.setText("0.00");
		contentPane.add(txtamt);
		txtamt.setColumns(10);
		
		JButton btnNewButton = new JButton("Deposit");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String acno=txtacno.getText();
				Date date = new Date();
				java.sql.Date sdate=new java.sql.Date(date.getTime());
				double debit= 0.00;
				double credit=Double.parseDouble(txtamt.getText());
				
				if (acno!=null) {
					Connection con=null;
					PreparedStatement pst=null;
					PreparedStatement pst1=null;
					double amt=Double.parseDouble(txtamt.getText());
					String query="UPDATE accounts SET balance = balance+? where account_number=?";
					String query1="INSERT INTO transactions(tr_date,debit,credit,details,account_no)VALUES(?,?,?,?,?)";
					try {
						
						con=Database.dbConnector();
						pst=con.prepareStatement(query);
						pst.setDouble(1, amt);
						pst.setString(2, acno);
						pst.executeUpdate();
						
						pst1=con.prepareStatement(query1);
						pst1.setDate(1, sdate);
						pst1.setDouble(2,debit);
						pst1.setDouble(3, credit);
						pst1.setString(4, "Deposit Done by self");
						pst1.setString(5, acno);
						pst1.executeUpdate();
						JOptionPane.showMessageDialog(null,"Deposit of Amt :"+amt+ " completed");
						pst.close();
						pst1.close();
						con.close();
						
					} catch (SQLException e1) {
						
						e1.printStackTrace();
					}
					
				}else
					JOptionPane.showMessageDialog(null,"Invalid account Number ");
			}
			
		});
		btnNewButton.setBounds(116, 123, 89, 33);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Close");
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				dispose();
				
			}
		});
		btnNewButton_1.setBounds(239, 123, 89, 33);
		contentPane.add(btnNewButton_1);
	}

	public JTextField getTxtacno() {
		return txtacno;
	}
	public JTextField getTxtamt() {
		return txtamt;
	}
}
