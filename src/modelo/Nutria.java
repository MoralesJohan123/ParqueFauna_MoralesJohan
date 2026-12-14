package modelo;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Nadador;

public class Nutria extends Mamifero implements Nadador, Caminante, Buceador {

    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Chirp chirp");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Nutria";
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
    public Nutria copia() {
        Nutria nuevo = new Nutria(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
