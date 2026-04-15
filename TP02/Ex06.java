import java.util.Scanner;
public class Ex06 {
  public static void main(String[] args) {
      Scanner leitura = new Scanner(System.in);
      
      String[][] arrayMultiNomes = {
          {"Jõao", "Maria", "Paulo"},
          {"Antônio", "Carla", "Juliana"},
      };
      
      for(int i = 0; i < arrayMultiNomes.length; i++){
          for (int j = 0; j < arrayMultiNomes[i].length; j++){
              System.out.println(arrayMultiNomes[i][j]);
          }
          System.out.println("");
      }
  }
}