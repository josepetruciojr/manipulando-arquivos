import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BlocoTryWithResources {

    public static void main(String[] args) {
        String path = "C:\\Users\\jose.azevedo\\Desktop\\automacao\\aut.txt";

        //o bloco try declara um ou mais recursos e garante que esses recursos serão fechados ao final do bloco.

        try (BufferedReader br = new BufferedReader(new FileReader(path))) { //no constrtutor do BufferedReader eu coloco o FileReader como argumento passando o path
            String line = br.readLine();
            while (line != null) {
                System.out.println(line);
                line = br.readLine();
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
