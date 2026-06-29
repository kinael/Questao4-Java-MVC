package model;

public class MultaProfessor implements CalculoMulta {
    private static final double VALOR_DIA = 1.0;


    public double calcular(Emprestimo e) {
        long dias = e.diasDeAtraso();
        return dias > 0 ? dias * VALOR_DIA : 0.0;
    }
}
