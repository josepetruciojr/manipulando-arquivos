import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ExercicioDeLeituraDeArquivos {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        List<Items> list = new ArrayList<>();

        System.out.println("Entre o caminho do arquivo: ");
        String sourceFileStr = sc.nextLine();

        //file encapsula o processo de acessar e trabalhar com o arquivo, criando um objeto passando um caminho
        File sourceFile = new File(sourceFileStr);
        String sourceFolderStr = sourceFile.getParent();

        boolean sucesso = new File(sourceFolderStr + "/out").mkdir();

        String targetFileStr = sourceFolderStr + "/out/summary.csv";

        try(BufferedReader br = new BufferedReader(new FileReader(sourceFileStr))){
            String itemCsv = br.readLine();
            while(itemCsv != null){
                String[] fields = itemCsv.split(",");
                String name = fields[0];
                double preco = Double.parseDouble(fields[1]);
                int quantidade = Integer.parseInt(fields[2]);

                list.add(new Items(name, preco, quantidade));

                itemCsv = br.readLine();
            }

            try(BufferedWriter bw = new BufferedWriter(new FileWriter(targetFileStr))){
                for (Items item : list){
                    bw.write(item.getNome() + ", " + String.format("%.2f", item.calcularPreco()));
                    bw.newLine();
                }
            }
            catch (IOException e){
                System.out.println("Error: " + e.getMessage());
            }
        }
        catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }



    }

    public static class Items{

        String nome;
        Double preco;
        Integer quantidade;

        public Items(){

        }

        public Items(String nome, Double preco, Integer quantidade){
            this.nome = nome;
            this.preco = preco;
            this.quantidade = quantidade;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public Integer getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(Integer quantidade) {
            this.quantidade = quantidade;
        }

        public Double getPreco() {
            return preco;
        }

        public void setPreco(Double preco) {
            this.preco = preco;
        }

        public Double calcularPreco(){
            return preco * quantidade;
        }
    }
}
