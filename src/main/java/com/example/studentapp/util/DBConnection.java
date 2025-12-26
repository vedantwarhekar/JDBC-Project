package com.example.studentapp.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

	public static Connection connection = null;
	
	static {
		try(InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("db.properties"))
		{
			Properties prop = new Properties();
			prop.load(input);
			
			String url = prop.getProperty("db.url");
			String user = prop.getProperty("db.username");
			String pass = prop.getProperty("db.password");
			String driver = prop.getProperty("db.driver");
			
			Class.forName(driver);
			connection = DriverManager.getConnection(url,user,pass);
		}catch(IOException | ClassNotFoundException | SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public static Connection getConnection()
	{
		return connection;
	}
}
