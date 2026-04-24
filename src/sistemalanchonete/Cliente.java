package sistemalanchonete;


public class Cliente {
    String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }
    
    void mostrarCliente(){
        System.out.println("Cliente: " + this.nome);
    }
        

}
