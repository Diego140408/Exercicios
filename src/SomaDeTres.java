import java.util.Scanner;

public class SomaDeTres{

public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
//solicita o primeiro numero 
System.out.print(" Digite o primeiro numero inteiro:");
float numero1 = scanner.nextInt();

//solicita o segundo numero 
System.out.print(" Digite o segundo numero inteiro:");
float numero2 = scanner.nextInt();

//solicita o terceiro numero 
System.out.print(" Digite o terceiro numero inteiro:");
float numero3 = scanner.nextInt();

// calcula a soma
float soma = numero1 + numero2 + numero3 ;

  float media = soma /3;


//Exibe o resultado
System.out.print(" A media dos tres numeros é:" + media);
scanner.close();


}
}