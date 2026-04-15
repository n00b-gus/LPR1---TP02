import java.util.Scanner;
public class Ex04 {
  public static void main(String[] args) {
      Scanner leitura = new Scanner(System.in);
      
      int[][] arrayMulti = {
          {10, 20, 30},
          {4, 5, 6}
      };
      
      for(int i = 0; i < arrayMulti.length; i++){
          for (int j = 0; j < arrayMulti[i].length; j++){
              System.out.println(arrayMulti[i][j]);
          }
	System.out.println("");
      }
  }
}