package modelo;

public abstract class Pez extends Animal {
    private String tipoAgua;

    public Pez(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat);
        setTipoAgua(tipoAgua);
    }

    public String getTipoAgua() { return tipoAgua; }

    public void setTipoAgua(String tipoAgua) {
        if (tipoAgua == null || tipoAgua.isBlank()) throw new IllegalArgumentException("Dato inválido: tipoAgua");
        this.tipoAgua = tipoAgua;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo de agua: " + tipoAgua);
    }
}
