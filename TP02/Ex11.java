import java.util.Scanner;
import org.apache.commons.math3.linear.*;

public class Ex11 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int n = 0;
	boolean repete = false;

        do {
            System.out.print("Digite a ordem da matriz (máx 10): ");
            n = leitura.nextInt();

	    if (n > 10){
		System.out.println("Valor Inválido!");
		System.out.println("");
		repete = true;
	    }else {
		repete = false;
	    }
        } while (repete == true);

        double[][] dados = new double[n][n];
        int contador = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                contador++;
                System.out.print("Digite o " + contador + "º valor: ");
                dados[i][j] = leitura.nextDouble();
            }
        }

        RealMatrix matriz = MatrixUtils.createRealMatrix(dados);

        double determinante = new LUDecomposition(matriz).getDeterminant();
		
	System.out.println("");
        System.out.println("Matriz Inversa:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                 System.out.print(matriz.getEntry(i, j) + "\t");
             }
	     System.out.println("");
	}

	System.out.println("O determinante da matriz é: " + determinante);
    }
}

/*
Comandos do terminal para rodar o programa
javac -cp ".;commons-math3-3.6.1.jar" Ex11.java
java -cp ".;commons-math3-3.6.1.jar" Ex11
*/