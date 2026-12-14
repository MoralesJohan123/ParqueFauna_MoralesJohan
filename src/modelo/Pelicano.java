package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Volador;

public class Pelicano extends Ave implements Volador, Nadador, Caminante {

    public Pelicano(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Groc groc");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pelícano";
    }

    @Override
    public void volar() {
        if (gastarEnergia(15)) System.out.println(getNombre() + " está volando");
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
    public Pelicano copia() {
        Pelicano nuevo = new Pelicano(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
