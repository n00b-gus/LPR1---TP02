import java.util.Scanner;
public class Ex02 {
  public static void main(String[] args) {
      Scanner leitura = new Scanner(System.in);
      
      Double[] arrayNumeros = new Double[10];
      Double maior = 0.0, soma = 0.0, media = 0.0;
      
      for(int i = 0; i < arrayNumeros.length; i++){
          System.out.println("Digite o " + (i + 1) + "° valor");
          arrayNumeros[i] = leitura.nextDouble();
      }
      
      for(int j = 0; j < arrayNumeros.length; j++){
          if (arrayNumeros[j] > maior){
              maior = arrayNumeros[j];
          }
          
          soma += arrayNumeros[j];
          
          media = soma / 10;
      }
      
      System.out.println("");
      System.out.println("Maior valor: " + maior);
      System.out.println("Soma dos valores: " + soma);
      System.out.println("Media dos valores: " + media);
  }
}