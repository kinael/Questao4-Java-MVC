package model;

public class Professor extends Usuario {
    public Professor(int id, String nome) {
        super(id, nome);
    }


    public int getLimiteItens() { return 10; }
    public CalculoMulta getEstrategiaMulta() { return new MultaProfessor(); }
}
