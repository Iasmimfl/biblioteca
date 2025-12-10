import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Multa {
    private String cliente;
    private String codigo;
    private Float valor;
    private LocalDate dataGerada;;
    private StatusMulta status;

    public Multa(String cliente, String codigo, Float valor, LocalDate dataGerada, StatusMulta status) {
        this.cliente = cliente;
        this.codigo = codigo;
        this.valor = valor;
        this.dataGerada = dataGerada;
        this.status = status;
    }

    public static void registrarMulta(ArrayList<Multa> multas, ArrayList<Cliente> clientes, Scanner scanner){
        System.out.println("DIGITE O CODIGO DA MULTA: ");
        String codigo = scanner.nextLine();

        System.out.println("DIGITE O CODIGO DO CLIENTE: ");
        String codCliente = scanner.nextLine();

        Cliente cliente = null;
        for(Cliente C : clientes){
            if(C.getCodigo().equals(codCliente)){
                cliente = C;
                break;
            }
        }

        if(cliente == null){
            System.out.println("CLIENTE NÃO ENCONTRADO. ");
            return;
        }
        System.out.println("DIGITE O VALOR DA MULTA: ");
        Float valor = scanner.nextFloat();
        scanner.nextLine();


        LocalDate hoje = LocalDate.now();

        multas.add(new Multa(codigo, codCliente, valor, hoje, StatusMulta.PENDENTE));
        System.out.println("MULTA REGISTRADA COM SUCESSO! ");

    }
}
