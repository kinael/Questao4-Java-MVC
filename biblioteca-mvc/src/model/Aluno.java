package model;


public class Aluno extends Usuario {

    public Aluno(int id, String nome) {
        super(id, nome);
    }


    public int getLimiteItens() { return 3; }
    public CalculoMulta getEstrategiaMulta() { return new MultaPadrao(); }
}
