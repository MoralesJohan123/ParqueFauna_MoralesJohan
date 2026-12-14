package modelo;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Nadador;

public class Foca extends Mamifero implements Nadador, Caminante, Buceador {

    public Foca(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Ar ar");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Foca";
    }

    @Override
    public void nadar() {
        if (gastarEnergia(10)) System.out.println(getNombre() + " está nadando");
    }

    @Override
    public void caminar() {
        if (gastarEnergia(5)) System.out.println(getNombre() + " está caminando");
    }

    @Override
    public void bucear() {
        if (gastarEnergia(18)) System.out.println(getNombre() + " está buceando");
    }

    @Override
    public Foca copia() {
        Foca nuevo = new Foca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
