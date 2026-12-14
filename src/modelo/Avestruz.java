package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Avestruz extends Ave implements Caminante, Corredor {

    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Bum bum");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Avestruz";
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
    public Avestruz copia() {
        Avestruz nuevo = new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        nuevo.setCantidadAlimentos(getCantidadAlimentos());
        return nuevo;
    }
}
