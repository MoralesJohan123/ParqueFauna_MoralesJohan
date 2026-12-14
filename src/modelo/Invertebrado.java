package modelo;

public abstract class Invertebrado extends Animal {
    private int numeroCorazones;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, int numeroCorazones) {
        super(id, nombre, edad, peso, energia, habitat);
        setNumeroCorazones(numeroCorazones);
    }

    public int getNumeroCorazones() { return numeroCorazones; }

    public void setNumeroCorazones(int numeroCorazones) {
        if (numeroCorazones <= 0) throw new IllegalArgumentException("Dato inválido: numeroCorazones");
        this.numeroCorazones = numeroCorazones;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Número de corazones: " + numeroCorazones);
    }
}
