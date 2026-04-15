import java.util.Scanner;
public class Ex05 {
  public static void main(String[] args) {
      Scanner leitura = new Scanner(System.in);
      
      int[][] arrayMulti = {
          {10, 20},
          {3, 4},
          {500, 600}
      };
      
      for(int i = 0; i < arrayMulti.length; i++){
          for (int j = 0; j < arrayMulti[i].length; j++){
              System.out.println(arrayMulti[i][j]);
          }
          System.out.println("");
      }
  }
}