package sistemalanchonete;
import java.util.ArrayList;


public class Pedido {
    Cliente cliente;
    Lanche lanche;
    
    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }
    
    ArrayList <Lanche> lanches = new ArrayList<>();
    void addLanches(Lanche lanche){
        this.lanches.add(lanche);
    }
    
    double calcularTotal(){
        double total = 0;
        for(Lanche l : lanches){
            total += l.preco;
        }
        return total;
    }
    
    double totalComImposto(){
        double total = calcularTotal();
        total = total + (total * 0.47);
        return total;
    }
    
    void mostrarPedido(){
        cliente.mostrarCliente();
        for(Lanche l : lanches){
            l.mostrarLanche();
        }
        System.out.println("Total do pedido: " + calcularTotal());
        System.out.printf("Total do pedido com imposto: %.2f\n", totalComImposto());
        
        
        
    }
}
