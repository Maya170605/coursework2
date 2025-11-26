package sample.xxx;


import java.sql.*;

public class DatabaseHadler3 extends Configs{
    Connection dbConnection;

    public Connection getDbConnection()
            throws ClassNotFoundException, SQLException {
        String connectionString = "jdbc:mysql://localhost:3306/zzz";
        Class<?> aClass = Class.forName("com.mysql.cj.jdbc.Driver");

        dbConnection = DriverManager.getConnection(connectionString, dbUser, dbPass);
        return dbConnection;
    }
    public void signUpColumn(Column column) {
        String insert = "insert into `column`(`columntype`, `columnlocation`) values(?,?)";

        try {

            PreparedStatement prSt = getDbConnection().prepareStatement(insert);
            prSt.setString(1, column.getColumntype());
            prSt.setString(2, column.getColumnlocation());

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
            ResultSet resultSet = statement.executeQuery("SELECT idcolumn, columntype, columnlocation FROM `column`");

            while (resultSet.next()) {
                int idcolumn = resultSet.getInt("idcolumn");
                String columntype = resultSet.getString("columntype");
                String columnlocation = resultSet.getString("columnlocation");

                System.out.println("idcolumnType: " + idcolumn + ", columntypeTable: " + columntype + ", columnlocationTable: " + columnlocation);
            }

            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
