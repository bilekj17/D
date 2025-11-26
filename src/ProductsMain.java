import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Path;

import static java.nio.file.Files.newBufferedReader;

public class ProductsMain {
    public static void main(String[] args) {
        Path vstup = Path.of("products.csv");
        String url = "jdbc:mysql://localhost/products";
        String user = "root";
        String password = "";

        try {
            BufferedReader reader = newBufferedReader(vstup);

            reader.lines();
            reader.readLine();

            while (reader.ready()) {
                String line = reader.readLine();
                String[] split = line.split(", ");
                
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
