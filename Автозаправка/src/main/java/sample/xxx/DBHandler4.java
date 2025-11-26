package sample.xxx;

import java.sql.*;

public class DBHandler4 extends Configs{
    Connection dbConnection;

    public Connection getDbConnection()
            throws ClassNotFoundException, SQLException {
        String connectionString = "jdbc:mysql://localhost:3306/zzz";
        Class<?> aClass = Class.forName("com.mysql.cj.jdbc.Driver");

        dbConnection = DriverManager.getConnection(connectionString, dbUser, dbPass);
        return dbConnection;
    }
    public void signUpFuel(Fuel fuel) {
        String insert = "insert into `fuel`(`fuelprice`, `fueltype`) values(?,?)";

        try {
            PreparedStatement prSt = getDbConnection().prepareStatement(insert);
            prSt.setString(1, fuel.getFuelprice());
            prSt.setString(2, fuel.getFueltype());

            prSt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zzz", "root", "1111");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT idfuel, fuelprice, fueltype FROM `fuel`");

            while (resultSet.next()) {
                int idfuel = resultSet.getInt("idfuel");
                String fuelprice = resultSet.getString("fuelprice");
                String fueltype = resultSet.getString("fueltype");

                System.out.println("idfuelTable: " + idfuel + ", priceTable: " + fuelprice + ", tyopeTable: " + fueltype);
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
