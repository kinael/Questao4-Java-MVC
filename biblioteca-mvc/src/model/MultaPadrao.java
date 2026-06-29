package model;

public class MultaPadrao implements CalculoMulta {
    private static final double VALOR_DIA = 2.0;


    public double calcular(Emprestimo e) {
        long dias = e.diasDeAtraso();
        return dias > 0 ? dias * VALOR_DIA : 0.0;
    }
}
