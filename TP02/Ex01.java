import java.util.Scanner;
public class Ex01 {
  public static void main(String[] args) {
      Scanner leitura = new Scanner(System.in);
      
      int val1, val2;
      
      System.out.println("Digite o primeiro valor:");
      val1 = leitura.nextInt();
      
      do{
          System.out.println("Digite um segundo valor maior que o primeiro");
          val2 = leitura.nextInt();
          
          if(val2 <= val1){
              System.out.println("Valor inválido!");
              System.out.println("Digite novamente!");
          }
          
          System.out.println("");
      }while(val2 <= val1);
      
      System.out.print(val1 + " < " + val2);
  }
}