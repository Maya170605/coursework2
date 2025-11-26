package sample.xxx;

import java.sql.*;


public class DatabaseHandler2 extends Configs{
    Connection dbConnection;
    public Connection getDbConnection() throws ClassNotFoundException, SQLException{
        String connectionString = "jdbc:mysql://localhost:3306/zzz";
        Class<?> aClass = Class.forName("com.mysql.cj.jdbc.Driver");

        dbConnection = DriverManager.getConnection(connectionString, dbUser, dbPass);
        return dbConnection;
    }
    public ResultSet getEmployee(Employee employee) {
        ResultSet resSet = null;
        String select = "select * from employee where employeename = ? and employeepassword = ?";
        try {
            PreparedStatement prSt = getDbConnection().prepareStatement(select);
            prSt.setString(1, employee.getEmployeename());
            prSt.setString(2, employee.getEmployeepassword());

            resSet = prSt.executeQuery();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return resSet;
    }

}
