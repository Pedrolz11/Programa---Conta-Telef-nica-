package Atividades;

import java.util.Locale;
import java.util.Scanner;

public class _ativtel {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira quantos minutos consumiu: ");
        int minutos = sc.nextInt();

        double conta = 50.0;
        if (minutos>100) {
            conta+= (minutos-100) * 2.0;
        }
        System.out.printf("Total = R$ %.2f%n", conta);
        sc.close();
    }
}
