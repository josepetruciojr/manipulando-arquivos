import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class LeituraArquivos {

    public static void main(String[] args) {

        File file = new File("C:\\Users\\jose.azevedo\\Desktop\\automacao\\aut.txt");

        Scanner sc = null;

        //necessário colocar em bloco try para capturar a exceção
        try {
            sc = new Scanner(file);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        } catch (
                IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally { //utilizado para fechar o scanner no caso de uma exception antes de abertura da leitura do arquivo
            if (sc != null) {
                sc.close();
            }
        }
    }
}