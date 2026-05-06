package BankingManagementSystem;
import java.sql.*;
import javax.swing.*;

public class Database {
	Connection con=null;
	public static Connection dbConnector() throws SQLException{
	String url = "jdbc:mysql://localhost/banking_system";
    String username = "root";
    String password = "Sana@25@07";
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);
            return con;
		}catch(Exception msg){
			JOptionPane.showMessageDialog(null,msg);
			return null;
			}
		
	}

}}
