package sistemalanchonete;


public class SistemaLanchonete {

    public static void main(String[] args) {
        
        Cliente cliente1 = new Cliente("Ana");
        cliente1.nome = "Ana";

        Lanche lanche1 = new Lanche("X-Burguer", 18.5);
        Lanche lanche2 = new Lanche("X-Bacon", 25.5);
        Lanche lanche3 = new Lanche("X-Tudo", 35.5);
       
        Pedido pedido1 = new Pedido(cliente1);
        pedido1.addLanches(lanche1);
        pedido1.addLanches(lanche2);
        pedido1.addLanches(lanche3);
        

        pedido1.mostrarPedido();
    }

}
