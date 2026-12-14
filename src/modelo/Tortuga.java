package modelo;

import contratos.Caminante;

public class Tortuga extends Reptil implements Caminante {

    public Tortuga(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": (sonido suave) Hmm");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Tortuga terrestre";
    }

    @Override
    public void caminar() {
        if (gastarEnergia(5)) System.out.println(getNombre() + " está caminando");
    }

    @Override
    public Tortuga copia() {
        Tortuga nuevo = new Tortuga(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
