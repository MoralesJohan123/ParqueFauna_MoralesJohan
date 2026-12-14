package modelo;

public abstract class Mamifero extends Animal {
    private String tipoPelaje;

    public Mamifero(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat);
        setTipoPelaje(tipoPelaje);
    }

    public String getTipoPelaje() { return tipoPelaje; }

    public void setTipoPelaje(String tipoPelaje) {
        if (tipoPelaje == null || tipoPelaje.isBlank()) throw new IllegalArgumentException("Dato inválido: tipoPelaje");
        this.tipoPelaje = tipoPelaje;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo de pelaje: " + tipoPelaje);
    }
}
