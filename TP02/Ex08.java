import java.util.Scanner;
public class Ex08 {
  public static void main(String[] args) {
      Scanner leitura = new Scanner(System.in);
      
      int constante, contador = 0;
      int[][] arrayMulti = new int [3][4];
      int[][] arrayMultiCopia = new int [3][4];
      
      for(int i = 0; i < arrayMulti.length; i++){
          for (int j = 0; j < arrayMulti[i].length; j++){
              contador++;
              System.out.println("Digite o valor " + contador + "° valor: ");
              arrayMulti[i][j] = leitura.nextInt();
          }
      }
      
      System.out.println("Digite a constante de multiplicaão: ");
      constante = leitura.nextInt();
      
      for(int k = 0; k < arrayMulti.length; k++){
          for (int l = 0; l < arrayMulti[k].length; l++){
              arrayMultiCopia[k][l] = arrayMulti[k][l] * constante;
          }
      }
      
      System.out.println("");
      System.out.println("Matriz pré-multiplicação");
      for(int m = 0; m < arrayMulti.length; m++){
          for (int n = 0; n < arrayMulti[m].length; n++){
              System.out.print(arrayMulti[m][n] + "\t");
          }
          System.out.println("\n");
      }
      
      System.out.println("");
      
      System.out.println("");
      System.out.println("Números pós-multiplicação:");
      for(int o = 0; o < arrayMultiCopia.length; o++){
          for (int p = 0; p < arrayMultiCopia[o].length; p++){
              System.out.print(arrayMultiCopia[o][p] + "\t");
          }
          System.out.println("\n");
      }
  }
}