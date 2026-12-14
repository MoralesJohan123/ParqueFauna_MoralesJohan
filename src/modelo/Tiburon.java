package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Tiburon extends Pez implements Nadador, Buceador {

    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, tipoAgua);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": (silencio)");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Tiburón";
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
    public Tiburon copia() {
        Tiburon nuevo = new Tiburon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoAgua());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
