import java.util.Scanner;

public class Atividade_01 {
    public static <string> void main(string[] args) {

        Scanner input = new Scanner(System.in);
        //Entrada
        System.out.println("Coloque á 1°nota");
        double nota1 = input.nextDouble();
        System.out.println("Coloque á 2°nota");
        double nota2 = input.nextDouble();
        System.out.println("Coloque á 3° nota");
        double nota3 = input.nextDouble();
        System.out.println("Coloque á 4° nota");
        double nota4 = input.nextDouble();
        System.out.println("Coloque á 5° nota");
        double nota5 = input.nextDouble();
        System.out.println("Coloque á 6° nota");
        double nota6 = input.nextDouble();
        System.out.println("Coloque á 7° nota");
        double nota7 = input.nextDouble();
        System.out.println("Coloque á 8° nota");
        double nota8 = input.nextDouble();

        //Processamento
        Double media_primeiro_bimestre = (nota1 + nota2) / 2;
        Double media_segundo_bimestre = (nota3 + nota4) / 2;
        Double media_terceiro_bimestre = (nota5 + nota6) / 2;
        Double media_quarto_bimestre = (nota7 + nota8) / 2;

        Double media_primeiro_semestre = (media_primeiro_bimestre + media_segundo_bimestre + media_terceiro_bimestre + media_quarto_bimestre) / 4;

        //atalho sout
        System.out.printf("\n1 Bimestre: %.2f", media_primeiro_bimestre);
        System.out.printf("\n2 Bimestre: %.2f", media_segundo_bimestre);
        System.out.printf("\n3 Bimestre: %.2f", media_terceiro_bimestre);
        System.out.printf("\n4 Bimestre: %.2f", media_quarto_bimestre);

        //saida
        Double resultado_final = (media_primeiro_bimestre + media_segundo_bimestre + media_terceiro_bimestre + media_quarto_bimestre) / 4;
        System.out.printf("\n\nresultado final: %.4f", resultado_final);


    }
}
