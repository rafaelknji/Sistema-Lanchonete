package sistemalanchonete;


public class Lanche {
    String nome;
    double preco;

    public Lanche(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }
    
    void mostrarLanche(){
        System.out.println(this.nome + "  R$ " + this.preco);
    }
    
    

}
