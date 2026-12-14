package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Cocodrilo extends Reptil implements Nadador, Caminante {

    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Grrr");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Cocodrilo";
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
    public Cocodrilo copia() {
        Cocodrilo nuevo = new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
