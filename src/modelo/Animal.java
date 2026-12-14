package modelo;

public abstract class Animal {

    // 1. ATRIBUTOS
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    // 2. CONSTRUCTOR
    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
    }

    // 3. MÉTODOS ABSTRACTOS
    public abstract void emitirSonido();
    public abstract String obtenerTipoAnimal();
    public abstract Animal copia();

    // 4. ACCIONES
    public void mostrarInformacion() {
        System.out.println("ID: " + id);
        System.out.println("Tipo: " + obtenerTipoAnimal());
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso);
        System.out.println("Energía: " + energia);
        System.out.println("Hábitat: " + habitat);
        System.out.println("Alimentaciones: " + cantidadAlimentos);
    }

    public void descansar() {
        aumentarEnergia(10);
    }

    public void descansar(int minutos) {
        if (minutos > 0) {
            aumentarEnergia(Math.min(minutos, 100));
        }
    }

    public void alimentar() {
        aumentarEnergia(20);
        cantidadAlimentos++;
    }

    public void alimentar(int cantidad) {
        if (cantidad > 0 && cantidad <= 100) {
            aumentarEnergia(cantidad * 5);
            cantidadAlimentos++;
        }
    }

    private void aumentarEnergia(int puntos) {
        energia = energia + puntos;
        if (energia > 100) {
            energia = 100;
        }
    }

    protected boolean gastarEnergia(int puntos) {
        if (energia < puntos) {
            System.out.println("Energía insuficiente");
            return false;
        }
        energia = energia - puntos;
        return true;
    }

    // 5. GETTERS Y SETTERS
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public double getPeso() { return peso; }
    public int getEnergia() { return energia; }
    public String getHabitat() { return habitat; }
    public int getCantidadAlimentos() { return cantidadAlimentos; }

    public void setId(int id) {
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser positivo");
        this.id = id;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre vacío");
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if (edad < 0) throw new IllegalArgumentException("La edad no puede ser negativa");
        this.edad = edad;
    }

    public void setPeso(double peso) {
        if (!(peso > 0)) throw new IllegalArgumentException("El peso debe ser mayor que cero");
        this.peso = peso;
    }

    public void setEnergia(int energia) {
        if (energia < 0 || energia > 100) throw new IllegalArgumentException("La energía va de 0 a 100");
        this.energia = energia;
    }

    public void setHabitat(String habitat) {
        if (habitat == null || habitat.isBlank()) throw new IllegalArgumentException("Hábitat vacío");
        this.habitat = habitat;
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        if (cantidadAlimentos < 0) throw new IllegalArgumentException("Cantidad negativa");
        this.cantidadAlimentos = cantidadAlimentos;
    }
}
