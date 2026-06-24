import java.sql.*;

public class SchemaDumper {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/resource planing";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            DatabaseMetaData metaData = conn.getMetaData();
            String[] types = {"TABLE"};
            ResultSet tables = metaData.getTables(null, null, "%", types);

            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                System.out.println("TABLE: " + tableName);
                
                ResultSet columns = metaData.getColumns(null, null, tableName, "%");
                while (columns.next()) {
                    String columnName = columns.getString("COLUMN_NAME");
                    String datatype = columns.getString("TYPE_NAME");
                    int columnSize = columns.getInt("COLUMN_SIZE");
                    System.out.println("  - " + columnName + " (" + datatype + "(" + columnSize + "))");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
