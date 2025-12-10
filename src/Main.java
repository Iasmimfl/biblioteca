import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Livro> livros = new ArrayList<>();
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();
        ArrayList<Multa> multas = new ArrayList<>();

        Livro livro = new Livro("", "", "", 0, 0, 0, null);
        Cliente cliente = new Cliente("", "", "", 0, "");

        int op;
        do {
            System.out.println("===================MENU==================");
            System.out.println("1 - CADASTRAR LIVRO                      ");
            System.out.println("2 - CADASTRAR CLIENTE                    ");
            System.out.println("3 - LISTAR TODOS OS LIVROS DISPONIVEI    ");
            System.out.println("4 - REGISTRAR EMPRÉSTIMO                 ");
            System.out.println("5 - REGISTRAR MULTA                      ");
            System.out.println("6 - SAIR                                 ");
            System.out.println("DIGITE AQUI: ");

            op = scanner.nextInt();
            scanner.nextLine();

            switch (op){
                case 1:
                    livro.cadastrarLivro(livros, scanner);
                    break;
                case 2:
                    cliente.cadastrarCliente(clientes, scanner);
                    break;
                case 3:
                    livro.exibirLivro(livros);
                    break;
                case 4:
                    Emprestimo.registrarEmprestimo(emprestimos, clientes, livros, scanner);
                    break;
                case 5:
                    Multa.registrarMulta(multas, clientes, scanner);
                case 6:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção Inválida. ");
            }

        }while (op!=6);
    }
}