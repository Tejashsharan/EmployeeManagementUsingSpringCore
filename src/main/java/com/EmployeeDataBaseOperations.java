package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDataBaseOperations {

	@Autowired
	DataBaseConnection dbconnection;

	@Autowired
	@Qualifier("scannerBean2")
	Scanner sc;

	public void insertEmployeeDetails() {

		String name;
		double sal;
		int dept;

		System.out.println("Enter the name of the employee: ");
		name = sc.next();

		System.out.println("Enter the sal of the employee: ");
		sal = sc.nextDouble();

		System.out.println("Enter the dept of the employee");
		dept = sc.nextInt();

		Connection connection = dbconnection.mysqlDbConnection();

		String query = "insert into employeedb.employeedetails (EmployeeName, EmployeeSal, EmployeeDept) values (?,?,?)";

		try {
			PreparedStatement ps = connection.prepareStatement(query);

			ps.setString(1, name);
			ps.setDouble(2, sal);
			ps.setInt(3, dept);

			ps.executeUpdate();

			System.out.println("Data entered successfully");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void getDetailsOfEmployee() {

		Connection connection = dbconnection.mysqlDbConnection();
		String query = "select * from employeedb.employeedetails";

		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				System.out.println("Employee ID: " + rs.getInt("EmployeeId"));
				System.out.println("Employee Name: " + rs.getString("EmployeeName"));
				System.out.println("Employee Salary: " + rs.getDouble("EmployeeSal"));
				System.out.println("Employee Department: " + rs.getInt("EmployeeDept"));
				System.out.println("----------------------------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void getEmployeeUsingId() {

		System.out.println("Enter Employee ID:");
		int id = sc.nextInt();

		Connection connection = dbconnection.mysqlDbConnection();
		String query = "select * from employeedb.employeedetails where EmployeeId=?";

		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				System.out.println("Employee ID: " + rs.getInt("EmployeeId"));
				System.out.println("Employee Name: " + rs.getString("EmployeeName"));
				System.out.println("Employee Salary: " + rs.getDouble("EmployeeSal"));
				System.out.println("Employee Department: " + rs.getInt("EmployeeDept"));
			} else {
				System.out.println("Employee not found");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void updateSalUsingId() {

		System.out.println("Enter Employee ID:");
		int id = sc.nextInt();

		System.out.println("Enter new salary:");
		double sal = sc.nextDouble();

		Connection connection = dbconnection.mysqlDbConnection();
		String query = "update employeedb.employeedetails set EmployeeSal=? where EmployeeId=?";

		try {
			PreparedStatement ps = connection.prepareStatement(query);

			ps.setDouble(1, sal);
			ps.setInt(2, id);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				System.out.println("Salary updated successfully");
			} else {
				System.out.println("Employee not found");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void deleteDetailsUsingId() {

		System.out.println("Enter Employee ID to delete:");
		int id = sc.nextInt();

		Connection connection = dbconnection.mysqlDbConnection();
		String query = "delete from employeedb.employeedetails where EmployeeId=?";

		try {
			PreparedStatement ps = connection.prepareStatement(query);

			ps.setInt(1, id);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				System.out.println("Employee deleted successfully");
			} else {
				System.out.println("Employee not found");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}