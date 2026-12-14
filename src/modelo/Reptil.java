package modelo;

public abstract class Reptil extends Animal {
    private double temperaturaCorporal;

    public Reptil(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat);
        setTemperaturaCorporal(temperaturaCorporal);
    }

    public double getTemperaturaCorporal() { return temperaturaCorporal; }

    public void setTemperaturaCorporal(double temperaturaCorporal) {
        if (!(temperaturaCorporal > 0)) throw new IllegalArgumentException("Dato inválido: temperaturaCorporal");
        this.temperaturaCorporal = temperaturaCorporal;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Temperatura corporal (°C): " + temperaturaCorporal);
    }
}
