import java.util.Scanner;
public class Ex09 {
  public static void main(String[] args) {
      Scanner leitura = new Scanner(System.in);
      
      boolean repete = false;
      int coluna = 0, linha = 0;
      
      do {
          System.out.println("Digite a quantidade de linhas da matriz(no máximo 10): ");
          linha = leitura.nextInt();
          
          if (linha > 10){
              repete = true;
              System.out.println("Valor inválido!");
          }
          else{
              System.out.println("Digite a quantidade de colunas da matriz(no máximo 10): ");
              coluna = leitura.nextInt();
              
              if (coluna > 10){
                  repete = true;
                  System.out.println("Valor Inválido!");
              }
              else{
                  repete = false;
              }
          }
      }while(repete == true);
      
      int[][] arrayMultiplo = new int [linha][coluna];
      
      int contador = 0;
      for(int i = 0; i < arrayMultiplo.length; i++){
          for (int j = 0; j < arrayMultiplo[i].length; j++){
              contador++;
              System.out.println("Digite o valor " + contador + "° valor: ");
              arrayMultiplo[i][j] = leitura.nextInt();
          } 
      }
      
      System.out.println("");
      System.out.println("Matriz normal:");
      
      for (int k = 0; k < linha; k++){
          for (int l = 0; l < coluna; l++){
              System.out.print(arrayMultiplo[k][l] + "\t");
          }
          System.out.println("");
      }
      
      int[][] arrayTransposto = new int [coluna][linha];
      
      for (int m = 0; m < linha; m++){
          for (int n = 0; n < coluna; n++){
              arrayTransposto[n][m] = arrayMultiplo[m][n];
          }
      }
      
      System.out.println("");
      System.out.println("Matriz transposta:");
      
      for (int o = 0; o < coluna; o++){
          for (int p = 0; p < linha; p++){
              System.out.print(arrayTransposto[o][p] + "\t");
          }
          System.out.println("");
      }
  }
}