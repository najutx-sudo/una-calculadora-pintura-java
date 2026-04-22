import java.util.Scanner;

public class CalculadoraPinturaSeuRa {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
   
    double alturaParede = 2.7;
    double rendimento_litro = 10.0;
    double desconto = 0.10;

    System.out.println("Digite a largura da parede em metros:");
    double larguraParede = sc.nextDouble();

    double areaParede = alturaParede * larguraParede;

    double areaTotal = areaParede * 4;
    
    double areaLiquida = areaTotal * (1-desconto);

    double litrosNecessarios = areaLiquida / rendimento_litro;
   
     System.out.println("Área total da parede: " + areaTotal + " metros quadrados");
     System.out.println("Área liquida da parede: " + areaLiquida + " metros quadrados");
     System.out.println("Litros necessários: " + litrosNecessarios + " litros");

    sc.close(); 
  } 
    
}
