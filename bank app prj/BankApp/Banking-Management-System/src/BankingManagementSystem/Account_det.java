package BankingManagementSystem;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import javax.swing.table.TableModel;

import com.mysql.cj.protocol.Resultset;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTable.PrintMode;
import javax.sql.ConnectionEvent;
import javax.swing.JButton;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Toolkit;

public class Account_det extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JLabel lblWelcome;
	public JLabel lblaccountno;
	public JLabel lblemail;
	public JLabel lblbal;
	public JTextField txtbal;
	public JTable table;
	private JScrollPane scrollPane;
	public JTextField txtaccno;
	public JTextField txtemail;
	String acno;
	
	
	
	
	public static void main(String[] args) {
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				
				
				try {
					
					Account_det frame = new Account_det();
					frame.setVisible(true);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	Connection con;
	PreparedStatement pst;
	
	
	/**
	 * Create the frame.
	 */
	public Account_det() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\LENOVO\\Desktop\\BankApp\\Banking-Management-System\\img\\bank.png"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(500, 300, 801, 530);
		setTitle("Account Details");
		contentPane = new JPanel();
		contentPane.setBackground(new Color(102, 204, 204));
		
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblWelcome = new JLabel("Welcome");
		lblWelcome.setForeground(new Color(255, 255, 255));
		lblWelcome.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 16));
		lblWelcome.setBounds(190, 11, 277, 30);
		contentPane.add(lblWelcome);
		
		JButton btnNewButton = new JButton("Transfer Cash");
		btnNewButton.setBackground(new Color(226, 226, 226));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
//				String email=txtemail.getText();
				String accno=txtaccno.getText();
				 double bal=Double.parseDouble(txtbal.getText());
				
				Transfer transfer;
				try {
					transfer = new Transfer();
					transfer.setVisible(true);
					transfer.txtaccno.setText(accno);
					transfer.txtbal.setText(String.valueOf(bal));
					transfer.txtaccno.setFocusable(isFocusable());
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
				
				
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton.setBounds(106, 399, 147, 33);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton(" Statement");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String accno=txtaccno.getText();
				String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
				MessageFormat header =new MessageFormat("Account Statement: Account Number :"+ accno);
				MessageFormat footer=new MessageFormat(" Printed on :"+date);
				try {
					table.print(PrintMode.NORMAL,  header, footer);
				} catch (PrinterException e1) {
					
					e1.printStackTrace();
				}
			}
		});
		btnNewButton_1.setBackground(new Color(226, 226, 226));
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton_1.setBounds(263, 447, 120, 33);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Exit");
		btnNewButton_2.setBackground(new Color(226, 226, 226));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton_2.setBounds(409, 447, 111, 33);
		contentPane.add(btnNewButton_2);
		
		lblaccountno = new JLabel("Account Number");
		lblaccountno.setBounds(555, 11, 86, 14);
		contentPane.add(lblaccountno);
		
		JLabel lblbal = new JLabel("Balance");
		lblbal.setBounds(555, 71, 46, 14);
		contentPane.add(lblbal);
		
		lblemail = new JLabel("Email");
		lblemail.setBounds(555, 46, 75, 14);
		contentPane.add(lblemail);
		
		txtbal = new JTextField();
		txtbal.setEditable(false);
		txtbal.setBackground(SystemColor.menu);
		txtbal.setBounds(643, 68, 86, 20);
		contentPane.add(txtbal);
		txtbal.setColumns(10);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(96, 96, 658, 292);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setFont((new Font("Tahoma", Font.PLAIN, 14)));
		scrollPane.setViewportView(table);
		
		table.setModel(new DefaultTableModel(
				
			new Object[][] {
			},
			new String[] {
				"ID", "Date", "Debit", "Credit", "Description"
				
			}
			
		)
				);
		JTableHeader header =table.getTableHeader();
		header.setBackground(new Color(102, 204, 204));
		header.setFont(new Font("Tahoma", Font.BOLD, 14));
		theader();
		
		
		txtemail = new JTextField();
		txtemail.setEditable(false);
		txtemail.setBackground(SystemColor.menu);
		txtemail.setBounds(643, 40, 132, 20);
		contentPane.add(txtemail);
		txtemail.setColumns(10);
		
		txtaccno = new JTextField();
		txtaccno.setEditable(false);
		txtaccno.setBackground(SystemColor.menu);
		txtaccno.setBounds(643, 8, 86, 20);
		contentPane.add(txtaccno);
		txtaccno.setColumns(10);
		
		JButton btnNewButton_3 = new JButton("Withdraw");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String acno=txtaccno.getText();
				double bal=Double.parseDouble(txtbal.getText());
				
				withdrawal witdrw =new withdrawal();
							
				witdrw.setVisible(true);
				witdrw.txtacno.setText(acno);
				witdrw.txtbal.setText(String.valueOf(bal));
				witdrw.txtamt.requestFocus();
				witdrw.txtamt.selectAll();
							
			}
		});
		btnNewButton_3.setBackground(new Color(226, 226, 226));
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton_3.setBounds(106, 447, 147, 33);
		contentPane.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Deposit");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String acno=txtaccno.getText();
				Deposit deposit =new Deposit();						
				deposit.setVisible(true);
				deposit.txtacno.setText(acno);				
				deposit.txtamt.requestFocus();
				deposit.txtamt.selectAll();
			}
		});
		btnNewButton_4.setBackground(new Color(226, 226, 226));
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton_4.setBounds(263, 399, 120, 33);
		contentPane.add(btnNewButton_4);
		
		JButton btnExpense = new JButton("Expense Tracker");
		btnExpense.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String acno=txtaccno.getText();
				Expensetracker exp=new Expensetracker();
				exp.txtacno.setText(acno);
				exp.setVisible(true);
				
						}
		});
		btnExpense.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnExpense.setBounds(409, 401, 147, 33);
		contentPane.add(btnExpense);
	}
	public JTable getTable() {
		return table;
	}
	public JLabel getLblWelcome() {
		return lblWelcome;
	}
		
	public JTextField gettxtbal() {
		return txtbal;
	}
	public JTable table() {
		return table;
	}
	
	public void theader() {
	DefaultTableCellRenderer right =new DefaultTableCellRenderer();
	right.setHorizontalAlignment(JLabel.RIGHT);
	table.setAutoResizeMode(table.AUTO_RESIZE_OFF);
	TableColumn col=table.getColumnModel().getColumn(0);
	col.setPreferredWidth(50);
	TableColumn col1=table.getColumnModel().getColumn(1);
	col1.setPreferredWidth(110);
	TableColumn col2=table.getColumnModel().getColumn(2);
	col2.setPreferredWidth(100);
	col2.setCellRenderer(right);
	TableColumn col3=table.getColumnModel().getColumn(3);
	col3.setPreferredWidth(100);
	col3.setCellRenderer(right);
	TableColumn col4=table.getColumnModel().getColumn(4);
	col4.setPreferredWidth(300);
		 	 
	}
	
	public  void AddRowtoTable(Object[] datarow) {
		DefaultTableModel model= (DefaultTableModel) table.getModel() ;		
		model.addRow(datarow);
		model.fireTableDataChanged();
		
	}
	public JTextField getTxtaccno() {
		return txtaccno;
	}
	public JTextField getTxtemail() {
		return txtemail;
	}
	
	}
