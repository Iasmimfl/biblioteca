import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Emprestimo {
    private String codigo;
    private Cliente cliente;
    private List<Livro> livros = new ArrayList<>();
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;

    public Emprestimo(String codigo, Cliente cliente, List<Livro> livros, LocalDate dataEmprestimo,
                      LocalDate dataDevolucaoPrevista) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.livros = livros;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public static void registrarEmprestimo(ArrayList<Emprestimo> emprestimos,
                                           ArrayList<Cliente> clientes,
                                           ArrayList<Livro> livros, Scanner scanner) {
        System.out.println("DIGITE O CODIGO DO EMPRESTIMO: ");
        String codigo = scanner.nextLine();

        System.out.println("DIGITE O CODIGO DO CLIENTE: ");
        String codCliente = scanner.nextLine();

        Cliente cliente = null;
        for (Cliente C : clientes) {
            if (C.getCodigo().equals(codCliente)) {
                cliente = C;
                break;
            }
        }

        if (cliente == null) {
            System.out.println("CLIENTE NÃO ENCONTRADO! ");
            return;
        }

        List<Livro> livrosEmprestados = new ArrayList<>();
        System.out.println("QUANTOS LIVROS DESEJA EMPRESTAR? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < quantidade; i++) {
            System.out.println("DIGITE O CODIGO DO LIVRO: ");
            String codLivro = scanner.nextLine();

            for (Livro l : livros) {
                if (l.getCodigo().equals(codLivro) && l.getEstoque() > 0) {
                    livrosEmprestados.add(l);
                    l.setEstoque(l.getEstoque() - 1);
                    break;
                }
            }
        }


        LocalDate hoje = LocalDate.now();
        LocalDate devolucaoPrevista = hoje.plusDays(7);

        emprestimos.add(new Emprestimo(codigo, cliente, livrosEmprestados, hoje, devolucaoPrevista));
        System.out.println("EMPRÉSTIMO REGISTRADO COM SUCESSO!");

    }
}