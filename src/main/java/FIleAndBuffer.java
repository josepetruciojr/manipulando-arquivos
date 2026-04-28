import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FIleAndBuffer {

    public static void main(String[] args) {

                String path = "C:\\Users\\jose.azevedo\\Desktop\\automacao\\aut.txt";
                BufferedReader br = null; //a classe BufferedReader encapsula e tem metodos para a leitura mais rápida
                FileReader fr = null;
                try {
                    fr = new FileReader(path); //leitura do arquivo
                    br = new BufferedReader(fr); //aqui eu passo como argumentos o filereader
                    String line = br.readLine();
                    while (line != null) {
                        System.out.println(line);
                        line = br.readLine();
                    }
                } catch (IOException e) {
                    System.out.println("Error: " + e.getMessage());
                } finally {
                    try { //com a possivel exceção que possa vir acontecer é necessário um bloco try dentro do finally
                        if (br != null)
                            br.close();
                        if (fr != null)
                            fr.close();
                    } catch (IOException e) {
                        e.printStackTrace();// caso aconteça ele captura o stack trace do problema.
                    }
                }
            }
        }

