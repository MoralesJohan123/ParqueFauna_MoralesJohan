package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Delfin extends Mamifero implements Nadador, Buceador {

    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Clic clic");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Delfín";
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
    public Delfin copia() {
        Delfin nuevo = new Delfin(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
