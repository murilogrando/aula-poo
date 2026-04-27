import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Gerente("Carlos", 5000));
        funcionarios.add(new Vendedor("Ana", 3000));

        for (Funcionario f : funcionarios) {
            System.out.println("Funcionário: " + f.nome);
            System.out.println("Bônus: R$ " + f.calcularBonus());
            System.out.println();
        }
    }
}