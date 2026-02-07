
import java.util.Scanner;
import model.*;
import repository.*;
import service.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        IChamadoRepository repository = new InMemoryChamadoRepository();
        ChamadoService service = new ChamadoService(repository);

        System.out.println("=== MEDCARE SUPPORT SYSTEM ===");

        System.out.print("Nome do paciente: ");
        String nomePaciente = scanner.nextLine();

        System.out.print("Documento do paciente: ");
        String docPaciente = scanner.nextLine();

        System.out.print("Endereco / Ala / Quarto: ");
        String endereco = scanner.nextLine();

        Cliente paciente = new Cliente(1, nomePaciente, docPaciente, endereco);

        System.out.print("Nome do tecnico: ");
        String nomeTecnico = scanner.nextLine();

        System.out.print("Documento do tecnico: ");
        String docTecnico = scanner.nextLine();

        System.out.print("Especialidade do tecnico: ");
        String especialidade = scanner.nextLine();

        Tecnico tecnico = new Tecnico(1, nomeTecnico, docTecnico, especialidade);

        System.out.print("Descricao do chamado: ");
        String descricaoChamado = scanner.nextLine();

        System.out.println("Categoria do chamado:");
        System.out.println("1 - Emergencia");
        System.out.println("2 - Consulta");
        System.out.println("3 - Exames");
        System.out.println("4 - TI Hospitalar");
        System.out.print("Escolha uma opcao: ");
        int opcao = scanner.nextInt();

        Categoria categoria = switch (opcao) {
            case 1 -> Categoria.EMERGENCIA;
            case 2 -> Categoria.CONSULTA;
            case 3 -> Categoria.EXAMES;
            default -> Categoria.TI_HOSPITALAR;
        };

        Chamado chamado = service.criarChamado(descricaoChamado, paciente, categoria);
        chamado.atribuirTecnico(tecnico);
        chamado.encerrarChamado();

        System.out.println("\n=== RESUMO DO CHAMADO ===");
        System.out.println("Paciente: " + paciente.getNome());
        System.out.println("Tecnico: " + tecnico.getNome());
        System.out.println("Categoria: " + categoria);
        System.out.println("Status final: Encerrado");

        scanner.close();
    }
}
