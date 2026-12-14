package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;

public class Jaguar extends Mamifero implements Nadador, Caminante, Trepador, Corredor {

    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Roar");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Jaguar";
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
    public void trepar() {
        if (gastarEnergia(12)) System.out.println(getNombre() + " está trepando");
    }

    @Override
    public void correr() {
        if (gastarEnergia(20)) System.out.println(getNombre() + " está corriendo");
    }

    @Override
    public Jaguar copia() {
        Jaguar nuevo = new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
