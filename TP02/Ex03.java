import java.util.Scanner;
public class Ex03 {
  public static void main(String[] args) {
      Scanner leitura = new Scanner(System.in);
      
      String loop;
      
      do{
          int quantidade;
          
          Double maior,
          menor,
          soma = 0.0,
          media = 0.0,
          qtdPositivos = 0.0,
          qtdNegativos = 0.0;
      
          do{
          System.out.println("Digite a quantidade de valores à serem armazenados(1 a 20):");
          quantidade = leitura.nextInt();
          
          if(quantidade < 0 || quantidade > 20){
              System.out.println("Tente Novamente!");
              System.out.println("O valor não deve ser maior que 20 ou negativo!");
              System.out.println("");
          }
          System.out.println("");
      }while(quantidade < 0 || quantidade > 20);
      
      Double[] arrayNumeros = new Double[quantidade];
      
      for(int i = 0; i < arrayNumeros.length; i++){
          System.out.println("Digite o " + (i + 1) + "° valor");
          arrayNumeros[i] = leitura.nextDouble();
      }
      
      maior = arrayNumeros[0];
      menor = arrayNumeros[0];
      
      for(int j = 0; j < arrayNumeros.length; j++){
          if (arrayNumeros[j] > maior){
              maior = arrayNumeros[j];
          }
          if (arrayNumeros[j] < menor){
              menor = arrayNumeros[j];
          }
          
          soma += arrayNumeros[j];
          
          if (arrayNumeros[j] < 0){
              qtdNegativos++;
          }
          else if (arrayNumeros[j] > 0){
              qtdPositivos++;
          }
      }
      
      media = soma / arrayNumeros.length;
      
      System.out.println("\nMaior valor: " + maior);
      System.out.println("Menor valor: " + menor);
      System.out.println("Soma dos valores: " + soma);
      System.out.println("Media dos valores: " + media);
      System.out.println("Porcentagens de valores positvos: " + ((qtdPositivos / arrayNumeros.length) * 100) + "%");
      System.out.println("Porcentagens de valores negativos: " + ((qtdNegativos / arrayNumeros.length) * 100) + "%");
      System.out.println("");
      
      leitura.nextLine();
      
      do{
          System.out.println("Deseja executar novamente?(S/N): ");
          loop = leitura.nextLine();
          
          if(!loop.equals("S") && !loop.equals("N")){
              System.out.println("Tente Novamente!");
              System.out.println("");
          }
          
          System.out.println("");
      }while(!loop.equals("S") && !loop.equals("N"));
      
      
    }while(loop.equals("S"));
    
    System.out.println("Programa Encerrado");
  }
}