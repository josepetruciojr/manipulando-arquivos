import java.io.File;
import java.util.Scanner;

public class CaminhoArquivo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a folder path: ");

        String strPath = sc.nextLine();
        File path = new File(strPath); //aqui ele solicita o caminho do arquivo

        System.out.println("getPath: " + path.getPath()); // pega o caminho completo
        System.out.println("getParent: " + path.getParent()); // pega o caminho e despreza o arquivo
        System.out.println("getName: " + path.getName()); // pega o nome do arquivo e despreza o caminho

        sc.close();
    }
}
