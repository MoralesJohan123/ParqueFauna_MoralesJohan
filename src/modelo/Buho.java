package modelo;

import contratos.Caminante;
import contratos.Volador;

public class Buho extends Ave implements Volador, Caminante {

    public Buho(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Uh uh");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Búho";
    }

    @Override
    public void volar() {
        if (gastarEnergia(15)) System.out.println(getNombre() + " está volando");
    }

    @Override
    public void caminar() {
        if (gastarEnergia(5)) System.out.println(getNombre() + " está caminando");
    }

    @Override
    public Buho copia() {
        Buho nuevo = new Buho(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
