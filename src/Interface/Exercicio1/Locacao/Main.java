package Interface.Exercicio1.Locacao;

import Interface.Exercicio1.Locacao.Entities.Locacao;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Informe os dados do carro");
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Retirada: ");
        String retirada = sc.nextLine();
        LocalDateTime DR = LocalDateTime.parse(retirada, formato);
        System.out.print("Devolução: ");
        String devolucao = sc.nextLine();
        LocalDateTime DD = LocalDateTime.parse(devolucao, formato);
        System.out.print("Valor por hora: ");
        Double valorPorHora = sc.nextDouble();
        System.out.print("Valor por dia: ");
        Double valorPorDia = sc.nextDouble();

        Locacao locacao = new Locacao(modelo, DR, DD, valorPorHora, valorPorDia);

        System.out.println();
        System.out.println("INVOICE:");
        System.out.println(locacao);

        sc.close();
    }
}
