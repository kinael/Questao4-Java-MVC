package view;
import model.Emprestimo;

public class EmprestimoView {
    public void mostrarEmprestimo(Emprestimo e) {
        System.out.println("=== Emprestimo realizado ===");
        System.out.println("Usuario : " + e.getUsuario().getNome());
        System.out.println("Item    : " + e.getItem().getTitulo()
                           + " (" + e.getItem().getTipo() + ")");
    }

    public void mostrarDevolucao(double multa) {

        if (multa > 0)
            System.out.printf("Devolucao com atraso. Multa: R$ %.2f%n", multa);
        else
            System.out.println("Devolucao no prazo. Sem multa.");
    }

    public void mostrarErro(String msg) {
        System.out.println("[ERRO] " + msg);
    }
    
}
