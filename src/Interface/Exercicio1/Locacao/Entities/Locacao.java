package Interface.Exercicio1.Locacao.Entities;

import Excecoes.Reserva.Model.Exception.DomainException;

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

    public int periodo() throws DomainException {
        if (retirada.isAfter(devolucao)){
            throw new DomainException("Data de devolução precisa ser maior que a data de retirada.");
        }
        return (int) Duration.between(retirada, devolucao).toMinutes();
    }

    public Double pagamentoBase() throws DomainException {
        if(periodo() <= 720){
            return Math.ceil((double) periodo() / 60) * valorPorHora;
        } else if (periodo() > 720 && periodo() <= 1440) {
            return valorPorDia;
        }

        return Math.ceil((double) periodo() / 1440) * valorPorDia;
    }

    public Double pagamentoTotal() throws DomainException {
        return pagamentoBase() + taxa();
    }

    public Double taxa() throws DomainException {
        if(pagamentoBase() > 100){
            return 0.15 * pagamentoBase();
        }else{
            return 0.20 * pagamentoBase();
        }
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();

        try {
            sb.append(periodo());
        } catch (DomainException e) {
            throw new RuntimeException(e);
        }
        sb.append("Pagamento base: ");
        try {
            sb.append(String.format("%.2f%n", pagamentoBase()));
        } catch (DomainException e) {
            throw new RuntimeException(e);
        }
        sb.append("Taxa: ");
        try {
            sb.append(String.format("%.2f%n", taxa()));
        } catch (DomainException e) {
            throw new RuntimeException(e);
        }
        sb.append("Pagamento total: ");
        try {
            sb.append(String.format("%.2f%n", pagamentoTotal()));
        } catch (DomainException e) {
            throw new RuntimeException(e);
        }

        return sb.toString();
    }
}
