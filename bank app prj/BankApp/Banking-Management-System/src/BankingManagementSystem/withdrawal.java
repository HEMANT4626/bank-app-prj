package BankingManagementSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;



import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

import java.sql.SQLException;

import java.util.Date;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;

public class withdrawal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JTextField txtacno;
	public JTextField txtamt;
	public JTextField txtbal;
	public JButton btncancel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					withdrawal frame = new withdrawal();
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
	public withdrawal() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\LENOVO\\Desktop\\BankApp\\Banking-Management-System\\img\\cash1.png"));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(650, 400, 448, 217);
		setTitle("Withdrawal Form");
		contentPane = new JPanel();
		contentPane.setBackground(new Color(102, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtacno = new JTextField();
		txtacno.setBounds(348, 0, 86, 20);
		contentPane.add(txtacno);
		txtacno.setColumns(10);
		txtacno.setVisible(false);
		
		JLabel lblNewLabel = new JLabel("Amt to Withdraw");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel.setBounds(24, 79, 108, 14);
		contentPane.add(lblNewLabel);
		
		txtamt = new JTextField();
		txtamt.setHorizontalAlignment(SwingConstants.RIGHT);
		txtamt.setText("0.00");
		txtamt.setBounds(142, 74, 86, 27);
		
		contentPane.add(txtamt);
		txtamt.setColumns(10);
		
		
		JButton btnwithdraw = new JButton("Withdraw");
		btnwithdraw.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String acno=txtacno.getText();
//				String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
				Date date = new Date();
				java.sql.Date sdate=new java.sql.Date(date.getTime());
				double debit= Double.parseDouble(txtamt.getText());
				double credit=0.00;
				int ID;
				String desc=null;
				if (acno!=null) {
					Connection con=null;
					
					PreparedStatement pst=null;
					PreparedStatement pst1=null;
					PreparedStatement pst2=null;
					double amt=Double.parseDouble(txtamt.getText());
					String query="UPDATE accounts SET balance = balance-? where account_number=?";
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
						pst1.setString(4, "Withdrawal by self");
						pst1.setString(5, acno);
						pst1.executeUpdate();
						JOptionPane.showMessageDialog(null,"Withdraw of Amt :"+amt+ " completed");
						pst.close();
						pst1.close();
						con.commit();							
												
						con.close();
						
					} catch (SQLException e1) {
						
						e1.printStackTrace();
					}
					
				}else
					JOptionPane.showMessageDialog(null,"Invalid account Number ");
			}
		});
		btnwithdraw.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnwithdraw.setBounds(139, 116, 106, 34);
		contentPane.add(btnwithdraw);
		
		JButton btncancel = new JButton("Close");
		btncancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btncancel.setFont(new Font("Tahoma", Font.BOLD, 12));
		btncancel.setBounds(255, 116, 89, 34);
		contentPane.add(btncancel);
		
		JLabel lblbal = new JLabel("Available Bal");
		lblbal.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblbal.setBounds(49, 33, 83, 14);
		contentPane.add(lblbal);
		
		txtbal = new JTextField();
		txtbal.setEditable(false);
		txtbal.setBounds(142, 31, 86, 27);
		contentPane.add(txtbal);
		txtbal.setColumns(10);
	}

	public JTextField getTxtacno() {
		return txtacno;
	}
	public JTextField getTxtbal() {
		return txtbal;
	}
}
