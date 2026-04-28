import java.io.File;
import java.util.Scanner;

public class ManipulandoPastas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a folder path: ");
        String strPath = sc.nextLine();
        File path = new File(strPath);

        File[] folders = path.listFiles(File::isDirectory); //lambda para listar os diretorios

        System.out.println("FOLDERS:");
        for (File folder : folders) {
            System.out.println(folder);
        }

        File[] files = path.listFiles(File::isFile); //lambda para listar os arquivos

        System.out.println("FILES:");
        for (File file : files) {
            System.out.println(file);
        }

        boolean success = new File(strPath + "\\subdir").mkdir(); // cria uma pasta dentro do diretorio armazenado na cama strPath

        System.out.println("Directory created successfully: " + success); //retorno o boolean de criação
        sc.close();
    }
}
