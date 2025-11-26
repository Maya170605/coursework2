package sample.xxx;

import java.sql.*;

public class DatabaseHandlerR extends Configs{
    Connection dbConnection;

    public Connection getDbConnection()
            throws ClassNotFoundException, SQLException {
        String connectionString = "jdbc:mysql://localhost:3306/zzz";
        Class<?> aClass = Class.forName("com.mysql.cj.jdbc.Driver");

        dbConnection = DriverManager.getConnection(connectionString, dbUser, dbPass);
        return dbConnection;
    }
    public void signUpRefueling(Refueling refueling) {
        String insert = "insert into `refueling`(`data`, `markaavto`,`fueltype`) values(?,?,?)";

        try {

            PreparedStatement prSt = getDbConnection().prepareStatement(insert);
            prSt.setString(1, refueling.getData());
            prSt.setString(2, refueling.getMarkaavto());
            prSt.setString(3, refueling.getFueltype());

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
            ResultSet resultSet = statement.executeQuery("SELECT idrefueling, data, markaavto, fueltype FROM `refueling`");

            while (resultSet.next()) {
                int idrefueling = resultSet.getInt("idrefueling");
                String data = resultSet.getString("data");
                String markaavto = resultSet.getString("markaavto");
                String fueltype = resultSet.getString("fueltype");

                System.out.println("idcolumnType: " + idrefueling + ", columntypeTable: " + data +
                        ", columnlocationTable: " + markaavto + "idcolumnType: " + fueltype);
            }

            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
