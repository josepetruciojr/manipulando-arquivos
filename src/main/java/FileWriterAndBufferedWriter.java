import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterAndBufferedWriter {

    public static void main(String[] args) {

        /*
        • Cria/recria o arquivo: new FileWriter(path)
        • Acrescenta ao arquivo existente: new FileWriter(path, true)
         */

        String[] lines = new String[] { "Good morning", "Good afternoon", "Good night" };
        String path = "C:\\Users\\jose.azevedo\\Desktop\\automacao\\aut1.txt";


        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))) { //para garantir que o doc criado não seja sobrescrito eu passo o true coomo argumento no FileWriter
            for (String line : lines) {
                bw.write(line); //como ele não pula uma linha a newLine() é chamada para isso
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
