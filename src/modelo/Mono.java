package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Mono extends Mamifero implements Caminante, Trepador {

    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Uh uh ah ah");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mono";
    }

    @Override
    public void caminar() {
        if (gastarEnergia(5)) System.out.println(getNombre() + " está caminando");
    }

    @Override
    public void trepar() {
        if (gastarEnergia(12)) System.out.println(getNombre() + " está trepando");
    }

    @Override
    public Mono copia() {
        Mono nuevo = new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
