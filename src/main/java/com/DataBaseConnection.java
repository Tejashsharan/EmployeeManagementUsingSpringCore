package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = "com")
@PropertySource("com/application.properties")
public class DataBaseConnection {
	@Value("${mysqlurl}")
	private String url;
	@Value("${mysqlusername}")
	private String user;
	@Value("${mysqlpassword}")
	private String password;
	@Value("${mysqlDriverClass}")
	private String driverClassName;
	private Connection connection;
	
	public Connection mysqlDbConnection() {
		System.out.println("This is for mysql connection");
		try {
			Class.forName(driverClassName);
			connection = DriverManager.getConnection(url, user, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return connection;
	}
	
	@Override
	public String toString() {
		return "DataBaseConnection [url=" + url + ", user=" + user + ", password=" + password + ", driverClassName="
				+ driverClassName + "]";
	}

	public void oracleDbConnection() {
		System.out.println("This is for orcle connection");
		
		try {
			DriverManager.getConnection("urloracle", "useroracle", "passwordoracle");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
