package model;

public abstract class Usuario {
    protected int id;
    protected String nome;
    public Usuario(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }


    public String getNome() { return nome; }
    public abstract int getLimiteItens();
    public abstract CalculoMulta getEstrategiaMulta();
}
