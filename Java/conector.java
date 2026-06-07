package Java;

import java.sql.Connection;
import java.sql.DriverManager;

public class conector {

    public static Connection getConnection() {
        Connection conn = null;
        try {
            String url = "jdbc:mysql://localhost:3306/galaxy_project";
            String user = "galaxy";
            String pass = ""; // sesuaikan dengan password MySQL

            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Koneksi berhasil");
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
        return conn;
    }
}
