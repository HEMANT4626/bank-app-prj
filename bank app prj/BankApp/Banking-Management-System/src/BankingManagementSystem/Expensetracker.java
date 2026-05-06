package BankingManagementSystem;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTable.PrintMode;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.print.PrinterException;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import javax.swing.JScrollPane;
import java.awt.Toolkit;

public class Expensetracker extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtmonth;
	private JTextField txtyear;
	private JTextField txttot;
	public JTextField txtacno;
	private JTable table;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Expensetracker frame = new Expensetracker();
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
	public Expensetracker() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\LENOVO\\Desktop\\BankApp\\Banking-Management-System\\img\\cash1.png"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(550, 350,800, 530);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Month");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel.setBounds(30, 37, 46, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Year");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1.setBounds(182, 37, 46, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Total Expense");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_2.setBounds(318, 37, 112, 14);
		contentPane.add(lblNewLabel_2);
		
		txtmonth = new JTextField();
		txtmonth.setFont(new Font("Tahoma", Font.BOLD, 12));
		txtmonth.setBounds(86, 34, 86, 20);
		contentPane.add(txtmonth);
		txtmonth.setColumns(10);
		
		txtyear = new JTextField();
		txtyear.setFont(new Font("Tahoma", Font.BOLD, 12));
		txtyear.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				Double tot1=0.00;
				String acno=txtacno.getText();
				String query="Select * from transactions where account_no = ? and month(tr_date)=? and year(tr_date)=?";
				int month=Integer.parseInt(txtmonth.getText().trim());
				int year=Integer.parseInt(txtyear.getText().trim());
				Connection con;
				PreparedStatement pst;
				int id;
				Date date;
				Double Amount;
				String Details;
				try {
					con=Database.dbConnector();
					pst=con.prepareStatement(query);
					pst.setString(1, acno);
					pst.setInt(2, month);
					pst.setInt(3, year);
					ResultSet rs= pst.executeQuery();
					while(rs.next()) {
						tot1=tot1+rs.getDouble("debit");
						AddRowtoTable(new Object[] {
								id= rs.getInt("ID"),
								date=rs.getDate("tr_date"),
								Amount=rs.getDouble("debit"),
								
								Details=rs.getString("details")
								
							});
					}
					
					txttot.setText(String.valueOf(tot1));
				} catch (SQLException e1) {
					
					e1.printStackTrace();
				}
			}
		});
		txtyear.setBounds(222, 34, 86, 20);
		contentPane.add(txtyear);
		txtyear.setColumns(10);
		
		txttot = new JTextField();
		txttot.setFont(new Font("Tahoma", Font.BOLD, 12));
		txttot.setBounds(411, 34, 86, 20);
		contentPane.add(txttot);
		txttot.setColumns(10);
		
		txtacno = new JTextField();
		txtacno.setBounds(610, 34, 86, 20);
		contentPane.add(txtacno);
		txtacno.setColumns(10);
		txtacno.setVisible(false);
		
		JButton btnexpense = new JButton("Print");
		btnexpense.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnexpense.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String accno=txtacno.getText();
				LocalDateTime date =  LocalDateTime.now();
				MessageFormat header =new MessageFormat("Account Statement: Account Number :"+ accno);
				MessageFormat footer=new MessageFormat(" Printed on :"+date);
				try {
					table.print(PrintMode.NORMAL,  header, footer);
				} catch (PrinterException e1) {
					
					e1.printStackTrace();
				}
				
			}
		});
		btnexpense.setBounds(166, 444, 89, 23);
		contentPane.add(btnexpense);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(86, 81, 552, 352);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID", "Date", "Amount", "Details"
			}
		));
		JTableHeader header =table.getTableHeader();
		header.setBackground(new Color(102, 204, 204));
		header.setFont(new Font("Tahoma", Font.BOLD, 14));
		theader();
		
		JButton btnNewButton = new JButton("Close");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton.setBounds(323, 444, 89, 23);
		contentPane.add(btnNewButton);
	}
	public JTextField getTxtacno() {
		return txtacno;
	}
	
	public  void AddRowtoTable(Object[] datarow) {
		DefaultTableModel model= (DefaultTableModel) table.getModel() ;		
		model.addRow(datarow);
		model.fireTableDataChanged();
	}
	public void theader() {
		DefaultTableCellRenderer right =new DefaultTableCellRenderer();
		right.setHorizontalAlignment(JLabel.RIGHT);
		table.setAutoResizeMode(table.AUTO_RESIZE_OFF);
		TableColumn col=table.getColumnModel().getColumn(0);
		col.setPreferredWidth(50);
		TableColumn col1=table.getColumnModel().getColumn(1);
		col1.setPreferredWidth(100);
		TableColumn col2=table.getColumnModel().getColumn(2);
		col2.setPreferredWidth(100);
		col2.setCellRenderer(right);
		TableColumn col3=table.getColumnModel().getColumn(3);
		col3.setPreferredWidth(250);
							 	 
		}
}
