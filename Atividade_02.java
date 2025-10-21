import java.util.Scanner;

public class Atividade_02 {
    public static void main(String[] args ){


            Scanner input = new Scanner (System.in);

            System.out.println("Coloque a quantidade de Ceulsius(°C) :");
            Double celsius = input.nextDouble();

            Double fahrenheit = (celsius * 9/5)+32;
            Double kelvin = (celsius + 273.15 );

            System.out.printf("\n Temperatura em fahrenheit %.1f",celsius);

            System.out.printf("\n Temperatura em fahrenheit %.1f",fahrenheit);

            System.out.printf("\n Temperatura Kelvin : %.2f",kelvin);

        }
        

}
