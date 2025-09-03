import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
		System.out.print("Digite o primeiro número: ");
		int num1 = scanner.nextInt();
		
		System.out.print("Digite o segundo número: ");
		int num2 = scanner.nextInt();
		
		int subtracao = num1 - num2;
		int multiplicacao = num1 * num2;
		int divisao = num1 / num2;
		
		System.out.println("subtração: " + subtracao);
		System.out.println("multiplicacao: " + multiplicacao);
		System.out.println("divisao: " + divisao);
	}
}