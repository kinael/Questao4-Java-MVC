import model.Aluno;
import model.Item;
import model.ItemFactory;
import model.Emprestimo;
import model.Usuario;
import view.EmprestimoView;
import controller.EmprestimoController;
import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {
        EmprestimoView view = new EmprestimoView();
        EmprestimoController controller = new EmprestimoController();

        Usuario aluno = new Aluno(1, "Lorenzo");
        Item livro = ItemFactory.criarItem("digital", "Clean Code", "Robert C. Martin");

        try {
            Emprestimo emp = controller.realizarEmprestimo(aluno, livro, 7);
            view.mostrarEmprestimo(emp);

            LocalDate dataDevolucao = LocalDate.now().plusDays(10);
            double multa = controller.devolver(emp, dataDevolucao);
            view.mostrarDevolucao(multa);


        } catch (Exception ex) {
            view.mostrarErro(ex.getMessage());
        }

        
    }
}
