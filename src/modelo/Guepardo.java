package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Guepardo extends Mamifero implements Caminante, Corredor {

    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Miau grr");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Guepardo";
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
    public Guepardo copia() {
        Guepardo nuevo = new Guepardo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
