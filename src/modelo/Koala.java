package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Koala extends Mamifero implements Caminante, Trepador {

    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Grunt");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Koala";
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
    public Koala copia() {
        Koala nuevo = new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
