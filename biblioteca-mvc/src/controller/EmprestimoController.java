package controller;
import model.Emprestimo;
import model.Item;
import model.Usuario;
import java.time.LocalDate;

public class EmprestimoController {


    public Emprestimo realizarEmprestimo(Usuario usuario, Item item, int diasPrazo) {
        if (!item.estaDisponivel()) {
            throw new IllegalStateException("Item indisponivel: " + item.getTitulo());
        }


        item.emprestar();
        LocalDate prazo = LocalDate.now().plusDays(diasPrazo);
        return new Emprestimo(usuario, item, prazo);
    }

    public double devolver(Emprestimo emprestimo, LocalDate dataDevolucao) {

        emprestimo.registrarDevolucao(dataDevolucao);
        return emprestimo.calcularMulta();
    }
    
}
