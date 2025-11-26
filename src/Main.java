import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.*;

import static java.nio.file.Files.newBufferedReader;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        Path vstup = Path.of("students.csv");
        String url = "jdbc:mysql://localhost/students";
        String user = "root";
        String password = "";
        try {
            try(Connection conn = DriverManager.getConnection(url, user, password); Statement stmt = conn.createStatement()) {
                String createTableSQL = """
                            CREATE TABLE IF NOT EXISTS students (
                            id_student INT PRIMARY KEY AUTO_INCREMENT,
                            name VARCHAR(50),
                            age INT,
                            classN VARCHAR(50)
                            )
                            """;
                stmt.executeUpdate(createTableSQL);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            BufferedReader reader = newBufferedReader(vstup);
            reader.lines();
            reader.readLine();

            while (reader.ready()) {
                String line = reader.readLine();
                String[] split = line.split(",");
                String name = split[0];
                int age = Integer.parseInt(split[1]);
                String classN = split[2];

                try(Connection conn  = DriverManager.getConnection(url, user, password)){
                    String prikazInsert = "INSERT INTO students (name, age, classN) VALUES(?,?,?)";
                    try(PreparedStatement pstmt = conn.prepareStatement(prikazInsert)){
                        pstmt.setString(1, name);
                        pstmt.setInt(2, age);
                        pstmt.setString(3, classN);
                        int pocetRadek = pstmt.executeUpdate();
                        System.out.println(pocetRadek);
                    }
                }catch (SQLException e){
                    e.printStackTrace();
                }
            }
            reader.close();
            try(Connection conn = DriverManager.getConnection(url, user, password)){
                String dotazSELECT = "SELECT * FROM students WHERE classN='1.A'";
                PreparedStatement stmt = conn.prepareStatement(dotazSELECT);
                ResultSet rs = stmt.executeQuery();
                while(rs.next()){
                    System.out.println("Name: " + rs.getString("name"));
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}