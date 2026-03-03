package co.uniquindio.poo;


import java.util.List;

public class Main {
    public static void main(String[] args) {

        //crear prototipo base (plantilla)
        PedidoPizza prototipoMozza = new PedidoPizza(
                "grande",
                "normal",
                List.of("Mozzarella", "salsa de tomate")
        );

        PedidoPizza mozzaAceitunas = prototipoMozza.clonar();
        mozzaAceitunas.agregarIngrediente("aceitunas");

        //variante con jamón
        PedidoPizza muzzaJamon =prototipoMozza.clonar();
        muzzaJamon.agregarIngrediente("jamon");

        //variante especial
        PedidoPizzaEspecial prototipoEspecial = new PedidoPizzaEspecial(
                "mediana",
                "masa fina",
                List.of("mozarella", "salsa"),
                true
        );

        PedidoPizzaEspecial especialConRucula = prototipoEspecial.clonar();
        especialConRucula.agregarIngrediente ("rúcula");

        //resultados
        System.out.println("Prototipo Base: " + prototipoMozza);
        System.out.println("Variante con aceitunas: " + mozzaAceitunas);
        System.out.println("Variante con jamón: " + muzzaJamon);
        System.out.println("Prototipo Especial: " + prototipoEspecial);
        System.out.println("Especial con rúcula: " + especialConRucula);
    }
}