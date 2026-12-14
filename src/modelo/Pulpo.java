package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Pulpo extends Invertebrado implements Nadador, Buceador {

    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat, int numeroCorazones) {
        super(id, nombre, edad, peso, energia, habitat, numeroCorazones);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": (silencio)");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pulpo";
    }

    @Override
    public void nadar() {
        if (gastarEnergia(10)) System.out.println(getNombre() + " está nadando");
    }

    @Override
    public void bucear() {
        if (gastarEnergia(18)) System.out.println(getNombre() + " está buceando");
    }

    @Override
    public Pulpo copia() {
        Pulpo nuevo = new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getNumeroCorazones());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
