
import java.util.ArrayList;
import java.util.Scanner;

public class Cliente {
    private String codigo;
    private String nome;
    private String email;
    private Integer telefone;
    private String  endereco;

    public Cliente(String codigo, String nome, String email, Integer telefone, String endereco){
        this.codigo = codigo;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
    }
    void cadastrarCliente(ArrayList<Cliente> clientes, Scanner scanner){
        System.out.println("DIGITE O CODIGO DO CLIENTE: ");
        String codigo = scanner.nextLine();

        System.out.println("DIGITE O NOME DO CLIENTE: ");
        String nome = scanner.nextLine();

        System.out.println("DIGITE O E-MAIL DO CLIENTE: ");
        String email = scanner.nextLine();

        System.out.println("DIGITE O TELEFONE DO CLIENTE: ");
        Integer telefone = scanner.nextInt();

        System.out.println("DIGITE O ENDEREÇO DO CLIENTE: ");
        String endereco = scanner.nextLine();

        clientes.add(new Cliente(codigo, nome, email, telefone, endereco));
        System.out.println("CLIENTE CADASTRADO COM SUCESSO!");
        
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
