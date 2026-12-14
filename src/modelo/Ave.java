package modelo;

public abstract class Ave extends Animal {
    private double envergaduraAlas;

    public Ave(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat);
        setEnvergaduraAlas(envergaduraAlas);
    }

    public double getEnvergaduraAlas() { return envergaduraAlas; }

    public void setEnvergaduraAlas(double envergaduraAlas) {
        if (!(envergaduraAlas > 0)) throw new IllegalArgumentException("Dato inválido: envergaduraAlas");
        this.envergaduraAlas = envergaduraAlas;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Envergadura de alas (m): " + envergaduraAlas);
    }
}
