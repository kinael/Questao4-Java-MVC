package model;

import java.time.LocalDate;

import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Usuario usuario;
    private Item item;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;
    private double valorMulta;


    public Emprestimo(Usuario usuario, Item item, LocalDate dataPrevista) {

        this.usuario = usuario;
        this.item = item;
        this.dataPrevista = dataPrevista;
    }

    public long diasDeAtraso() {
        LocalDate ref = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();
        long dias = ChronoUnit.DAYS.between(dataPrevista, ref);
        return Math.max(dias, 0);
    }

    public boolean estaAtrasado() {
        return diasDeAtraso() > 0;
    }

    public double calcularMulta() {
        this.valorMulta = usuario.getEstrategiaMulta().calcular(this);
        return valorMulta;
    }

    public void registrarDevolucao(LocalDate data) {
        this.dataDevolucao = data;
        item.devolver();
    }
    public Usuario getUsuario() { return usuario; }
    public Item getItem()       { return item; }
}
