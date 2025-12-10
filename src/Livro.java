import java.util.ArrayList;
import java.util.Scanner;

public class Livro {
    private String codigo;
    private String titulo;
    private String autor;
    private Integer ano;
    private Integer valor;
    private Integer estoque;
    private Categoria categoria;

    public Livro(String codigo, String titulo, String autor, Integer ano, Integer valor, Integer estoque, Categoria categoria) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.valor = valor;
        this.estoque = estoque;
        this.categoria = categoria;
    }


    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Integer getAno() {
        return ano;
    }

    public Integer getValor() {
        return valor;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }

    public Categoria getCategoria() {
        return categoria;


    }

    void cadastrarLivro(ArrayList<Livro> livros, Scanner scanner) {

        System.out.println("DIGITE O CODIGO DO LIVRO: ");
        String codigo = scanner.nextLine();

        System.out.println("DIGITE O TITULO DO LIVRO: ");
        String titulo = scanner.nextLine();

        System.out.println("DIGITE O AUTOR DO LIVRO: ");
        String autor = scanner.nextLine();

        System.out.println("DIGITE O ANO DE PUBLICAÇÃO: ");
        Integer ano = scanner.nextInt();

        System.out.println("DIGITE O VALOR DO LIVRO: ");
        Integer valor = scanner.nextInt();
        scanner.nextLine();

        System.out.println("DIGITE O ESTOQUE DO LIVRO: ");
        Integer estoque = scanner.nextInt();
        scanner.nextLine();

        System.out.println("DIGITE O NOME DA CATEGORIA: ");
        String nomeCategoria = scanner.nextLine();

        System.out.println("DIGITE O CODIGO DA CATEGORIA: ");
        String codCategoria = scanner.nextLine();

        Categoria categoria = new Categoria(codCategoria, nomeCategoria);

        livros.add(new Livro(codigo, titulo, autor, ano, valor, estoque, categoria));
        System.out.println("LIVRO CADASTRADO COM SUCESSO! ");

    }

    void exibirLivro(ArrayList<Livro> livros){
        for(Livro l : livros){
            System.out.println("CÓDIGO" + l.codigo +
                        "TITULO" + l.titulo +
                        "Autor" + l.autor +
                        "Ano" + l.ano +
                        "Estoque" + l.estoque +
                        "Categoria:" + l.categoria.getNome());
            }
        }

}
