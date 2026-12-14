package modelo;

import contratos.Nadador;

public class Salmon extends Pez implements Nadador {

    public Salmon(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, tipoAgua);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": (silencio)");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Salmón";
    }

    @Override
    public void nadar() {
        if (gastarEnergia(10)) System.out.println(getNombre() + " está nadando");
    }

    @Override
    public Salmon copia() {
        Salmon nuevo = new Salmon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoAgua());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
