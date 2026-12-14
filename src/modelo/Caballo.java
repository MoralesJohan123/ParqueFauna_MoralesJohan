package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Caballo extends Mamifero implements Caminante, Corredor {

    public Caballo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Hiii");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Caballo";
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
    public Caballo copia() {
        Caballo nuevo = new Caballo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
