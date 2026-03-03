package co.uniquindio.poo;

import java.util.ArrayList;
import java.util.List;

//prototipo concreto
public class PedidoPizza implements PrototipoPizza<PedidoPizza>{


    private String tamanio;
    private String tipoMasa;
    private List<String> ingredientes;

    //Constructor
    public PedidoPizza(String tamanio, String tipoMasa, List<String> ingredientes) {
        this.tamanio = tamanio;
        this.tipoMasa = tipoMasa;
        this.ingredientes = new ArrayList<>(ingredientes);
    }
    //Constructor copia
    public PedidoPizza(PedidoPizza prototipo){
        this.tamanio = prototipo.tamanio;
        this.tipoMasa = prototipo.tipoMasa;
        this.ingredientes = prototipo.ingredientes;
    }

    @Override
    public PedidoPizza clonar() {
        return new PedidoPizza(this);
    }
    //metodo para agregar ingredientes
    public void agregarIngrediente(String ingrediente){
        ingredientes.add(ingrediente);
    }

    @Override
    public String toString() {
        return "PedidoPizza{" +
                "tamanio='" + tamanio + '\'' +
                ", tipoMasa='" + tipoMasa + '\'' +
                ", ingredientes=" + ingredientes +
                '}';
    }
}
