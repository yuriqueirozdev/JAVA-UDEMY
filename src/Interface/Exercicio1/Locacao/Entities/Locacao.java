package Interface.Exercicio1.Locacao.Entities;

import java.time.Duration;
import java.time.LocalDateTime;

public class Locacao {
    private String modelo;
    private LocalDateTime retirada;
    private LocalDateTime devolucao;
    private Double valorPorHora;
    private Double valorPorDia;

    public Locacao() {
    }

    public Locacao(String modelo, LocalDateTime retirada, LocalDateTime devolucao, Double valorPorHora, Double valorPorDia) {
        this.modelo = modelo;
        this.retirada = retirada;
        this.devolucao = devolucao;
        this.valorPorHora = valorPorHora;
        this.valorPorDia = valorPorDia;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public LocalDateTime getRetirada() {
        return retirada;
    }

    public void setRetirada(LocalDateTime retirada) {
        this.retirada = retirada;
    }

    public LocalDateTime getDevolucao() {
        return devolucao;
    }

    public void setDevolucao(LocalDateTime devolucao) {
        this.devolucao = devolucao;
    }

    public Double getValorPorHora() {
        return valorPorHora;
    }

    public void setValorPorHora(Double valorPorHora) {
        this.valorPorHora = valorPorHora;
    }

    public Double getValorPorDia() {
        return valorPorDia;
    }

    public void setValorPorDia(Double valorPorDia) {
        this.valorPorDia = valorPorDia;
    }

    public int periodo(){
        return (int) Duration.between(retirada, devolucao).toMinutes();
    }

    public Double pagamentoBase(){
        if(periodo() <= 720){
            return Math.ceil((double) periodo() / 60) * valorPorHora;
        } else if (periodo() > 720 && periodo() <= 1440) {
            return valorPorDia;
        }

        return Math.ceil((double) periodo() / 1440) * valorPorDia;
    }

    public Double pagamentoTotal(){
        return pagamentoBase() + taxa();
    }

    public Double taxa(){
        if(pagamentoBase() > 100){
            return 0.15 * pagamentoBase();
        }else{
            return 0.20 * pagamentoBase();
        }
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();

        sb.append(periodo());
        sb.append("Pagamento base: ");
        sb.append(String.format("%.2f%n", pagamentoBase()));
        sb.append("Taxa: ");
        sb.append(String.format("%.2f%n", taxa()));
        sb.append("Pagamento total: ");
        sb.append(String.format("%.2f%n", pagamentoTotal()));

        return sb.toString();
    }
}
