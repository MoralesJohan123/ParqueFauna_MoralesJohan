package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;

public class Perro extends Mamifero implements Nadador, Caminante, Corredor {

    public Perro(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Guau guau");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Perro";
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
    public void correr() {
        if (gastarEnergia(20)) System.out.println(getNombre() + " está corriendo");
    }

    @Override
    public Perro copia() {
        Perro nuevo = new Perro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
