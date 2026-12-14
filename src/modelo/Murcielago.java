package modelo;

import contratos.Volador;

public class Murcielago extends Mamifero implements Volador {

    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Iik iik");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Murciélago";
    }

    @Override
    public void volar() {
        if (gastarEnergia(15)) System.out.println(getNombre() + " está volando");
    }

    @Override
    public Murcielago copia() {
        Murcielago nuevo = new Murcielago(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
