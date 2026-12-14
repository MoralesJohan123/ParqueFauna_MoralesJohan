package modelo;

import contratos.Caminante;
import contratos.Volador;

public class Aguila extends Ave implements Volador, Caminante {

    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Kiii kiii");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Águila";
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
    public Aguila copia() {
        Aguila nuevo = new Aguila(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
