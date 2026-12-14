package app;

import contratos.*;
import modelo.*;
import servicios.ParqueFauna;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final ParqueFauna parque = new ParqueFauna();

    private static final String[] TIPOS = {
            "Pato", "Águila", "Pingüino", "Tortuga terrestre", "Delfín",
            "Ganso", "Cisne", "Foca", "Elefante", "Murciélago",
            "Avestruz", "Tiburón", "Cocodrilo", "Hipopótamo", "Flamenco",
            "Perro", "Orca", "Pelícano", "Caballo", "Búho",
            "Salmón", "Mono", "Jaguar", "Guepardo", "Koala",
            "Nutria", "Pulpo"
    };

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ");
            switch (opcion) {
                case 1 -> registrar();
                case 2 -> mostrarLista(parque.getAnimales());
                case 3 -> buscarPorId();
                case 4 -> mostrarLista(parque.buscarPorNombre(leerTexto("Nombre: ")));
                case 5 -> modificar();
                case 6 -> eliminar();
                case 7 -> escucharSonidos();
                case 8 -> clasificarPorTipo();
                case 9 -> menuCapacidades();
                case 10 -> menuActividades();
                case 11 -> alimentar();
                case 12 -> descansar();
                case 13 -> duplicar();
                case 14 -> variasCapacidades();
                case 15 -> estadisticas();
                case 0 -> System.out.println("Hasta pronto");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("""

                ===== PARQUE DE FAUNA =====
                1. Registrar animal
                2. Mostrar todos los animales
                3. Buscar animal por ID
                4. Buscar animal por nombre
                5. Modificar información de un animal
                6. Eliminar animal
                7. Escuchar sonidos
                8. Clasificar animales por tipo
                9. Clasificar animales por capacidad
                10. Ejecutar actividad de un animal
                11. Alimentar animal
                12. Permitir descansar a un animal
                13. Duplicar animal
                14. Mostrar animales con varias capacidades
                15. Mostrar estadísticas
                0. Salir""");
    }

    // ---------- Lectura de datos ----------
    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        if (!sc.hasNextLine()) System.exit(0);
        return sc.nextLine().trim();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero");
            }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leerTexto(mensaje).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número");
            }
        }
    }

    private static Animal pedirAnimal() {
        Animal a = parque.buscarPorId(leerEntero("ID del animal: "));
        if (a == null) System.out.println("No existe un animal con ese ID");
        return a;
    }

    // ---------- Opciones del menú ----------
    private static void registrar() {
        for (int i = 0; i < TIPOS.length; i++) {
            System.out.println((i + 1) + ". " + TIPOS[i]);
        }
        int tipo = leerEntero("Tipo de animal: ");
        if (tipo < 1 || tipo > TIPOS.length) {
            System.out.println("Opción inválida");
            return;
        }

        try {
            int id = leerEntero("ID: ");
            if (parque.buscarPorId(id) != null) {
                System.out.println("Rechazado: el ID ya existe");
                return;
            }
            String nombre = leerTexto("Nombre: ");
            int edad = leerEntero("Edad: ");
            double peso = leerDecimal("Peso (kg): ");
            int energia = leerEntero("Energía (0-100): ");
            String habitat = leerTexto("Hábitat: ");

            parque.registrar(crear(tipo, id, nombre, edad, peso, energia, habitat));
            System.out.println("Registro exitoso");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }

    private static Animal crear(int tipo, int id, String nom, int edad, double peso, int en, String hab) {
        return switch (tipo) {
            case 1 -> new Pato(id, nom, edad, peso, en, hab, leerDecimal("Envergadura de alas (m): "));
            case 2 -> new Aguila(id, nom, edad, peso, en, hab, leerDecimal("Envergadura de alas (m): "));
            case 3 -> new Pinguino(id, nom, edad, peso, en, hab, leerDecimal("Envergadura de alas (m): "));
            case 4 -> new Tortuga(id, nom, edad, peso, en, hab, leerDecimal("Temperatura corporal: "));
            case 5 -> new Delfin(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 6 -> new Ganso(id, nom, edad, peso, en, hab, leerDecimal("Envergadura de alas (m): "));
            case 7 -> new Cisne(id, nom, edad, peso, en, hab, leerDecimal("Envergadura de alas (m): "));
            case 8 -> new Foca(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 9 -> new Elefante(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 10 -> new Murcielago(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 11 -> new Avestruz(id, nom, edad, peso, en, hab, leerDecimal("Envergadura de alas (m): "));
            case 12 -> new Tiburon(id, nom, edad, peso, en, hab, leerTexto("Tipo de agua: "));
            case 13 -> new Cocodrilo(id, nom, edad, peso, en, hab, leerDecimal("Temperatura corporal: "));
            case 14 -> new Hipopotamo(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 15 -> new Flamenco(id, nom, edad, peso, en, hab, leerDecimal("Envergadura de alas (m): "));
            case 16 -> new Perro(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 17 -> new Orca(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 18 -> new Pelicano(id, nom, edad, peso, en, hab, leerDecimal("Envergadura de alas (m): "));
            case 19 -> new Caballo(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 20 -> new Buho(id, nom, edad, peso, en, hab, leerDecimal("Envergadura de alas (m): "));
            case 21 -> new Salmon(id, nom, edad, peso, en, hab, leerTexto("Tipo de agua: "));
            case 22 -> new Mono(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 23 -> new Jaguar(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 24 -> new Guepardo(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 25 -> new Koala(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 26 -> new Nutria(id, nom, edad, peso, en, hab, leerTexto("Tipo de pelaje: "));
            case 27 -> new Pulpo(id, nom, edad, peso, en, hab, leerEntero("Número de corazones: "));
            default -> throw new IllegalArgumentException("Tipo inválido");
        };
    }

    private static void mostrarLista(ArrayList<Animal> lista) {
        if (lista.isEmpty()) System.out.println("No hay animales para mostrar");
        for (Animal a : lista) {
            System.out.println("--------------------");
            a.mostrarInformacion(); // polimorfismo
        }
    }

    private static void buscarPorId() {
        Animal a = pedirAnimal();
        if (a != null) a.mostrarInformacion();
    }

    private static void modificar() {
        Animal a = pedirAnimal();
        if (a == null) return;
        System.out.println("1. Nombre  2. Edad  3. Peso  4. Energía  5. Hábitat  0. Regresar");
        int op = leerEntero("Dato a modificar: ");
        try {
            switch (op) {
                case 1 -> a.setNombre(leerTexto("Nuevo nombre: "));
                case 2 -> a.setEdad(leerEntero("Nueva edad: "));
                case 3 -> a.setPeso(leerDecimal("Nuevo peso: "));
                case 4 -> a.setEnergia(leerEntero("Nueva energía: "));
                case 5 -> a.setHabitat(leerTexto("Nuevo hábitat: "));
                case 0 -> { return; }
                default -> {
                    System.out.println("Opción inválida");
                    return;
                }
            }
            System.out.println("Dato actualizado");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }

    private static void eliminar() {
        if (parque.eliminar(leerEntero("ID del animal: "))) {
            System.out.println("Animal eliminado");
        } else {
            System.out.println("No existe un animal con ese ID");
        }
    }

    private static void escucharSonidos() {
        if (parque.getAnimales().isEmpty()) System.out.println("No hay animales registrados");
        for (Animal a : parque.getAnimales()) {
            a.emitirSonido();
        }
    }

    private static void clasificarPorTipo() {
        String[] grupos = {"Mamíferos", "Aves", "Reptiles", "Peces", "Invertebrados"};
        for (int i = 0; i < grupos.length; i++) {
            System.out.println("== " + grupos[i] + " ==");
            for (Animal a : parque.getAnimales()) {
                boolean pertenece = switch (i) {
                    case 0 -> a instanceof Mamifero;
                    case 1 -> a instanceof Ave;
                    case 2 -> a instanceof Reptil;
                    case 3 -> a instanceof Pez;
                    default -> a instanceof Invertebrado;
                };
                if (pertenece) System.out.println(resumen(a));
            }
        }
    }

    private static String resumen(Animal a) {
        return a.getId() + " - " + a.getNombre() + " (" + a.obtenerTipoAnimal() + ")";
    }

    private static void menuCapacidades() {
        int op;
        do {
            System.out.println("1. Voladores  2. Nadadores  3. Caminantes  4. Trepadores  5. Corredores  6. Buceadores  0. Regresar");
            op = leerEntero("Opción: ");
            switch (op) {
                case 1 -> listar(parque.getVoladores());
                case 2 -> listar(parque.getNadadores());
                case 3 -> listar(parque.getCaminantes());
                case 4 -> listar(parque.getTrepadores());
                case 5 -> listar(parque.getCorredores());
                case 6 -> listar(parque.getBuceadores());
                case 0 -> { }
                default -> System.out.println("Opción inválida");
            }
        } while (op != 0);
    }

    private static void listar(ArrayList<?> lista) {
        if (lista.isEmpty()) System.out.println("La lista está vacía");
        for (Object o : lista) {
            System.out.println(resumen((Animal) o));
        }
    }

    private static void menuActividades() {
        int op;
        do {
            System.out.println("1. Volar  2. Nadar  3. Caminar  4. Trepar  5. Correr  6. Bucear  0. Regresar");
            op = leerEntero("Actividad: ");
            if (op == 0) return;
            if (op < 0 || op > 6) {
                System.out.println("Opción inválida");
                continue;
            }
            Animal a = pedirAnimal();
            if (a == null) continue;

            // instanceof antes del casting
            if (op == 1 && a instanceof Volador) ((Volador) a).volar();
            else if (op == 2 && a instanceof Nadador) ((Nadador) a).nadar();
            else if (op == 3 && a instanceof Caminante) ((Caminante) a).caminar();
            else if (op == 4 && a instanceof Trepador) ((Trepador) a).trepar();
            else if (op == 5 && a instanceof Corredor) ((Corredor) a).correr();
            else if (op == 6 && a instanceof Buceador) ((Buceador) a).bucear();
            else {
                System.out.println("Capacidad no soportada");
                continue;
            }
            System.out.println("Energía actual: " + a.getEnergia());
        } while (op != 0);
    }

    private static void alimentar() {
        Animal a = pedirAnimal();
        if (a == null) return;
        int cantidad = leerEntero("Cantidad (0 = ración normal): ");
        if (cantidad == 0) {
            a.alimentar();
        } else if (cantidad > 0 && cantidad <= 100) {
            a.alimentar(cantidad);
        } else {
            System.out.println("Cantidad inválida (1 a 100)");
            return;
        }
        System.out.println("Energía actual: " + a.getEnergia());
    }

    private static void descansar() {
        Animal a = pedirAnimal();
        if (a == null) return;
        int minutos = leerEntero("Minutos (0 = descanso normal): ");
        if (minutos < 0) {
            System.out.println("Minutos inválidos");
            return;
        }
        if (minutos == 0) a.descansar();
        else a.descansar(minutos);
        System.out.println("Energía actual: " + a.getEnergia());
    }

    private static void duplicar() {
        Animal a = pedirAnimal();
        if (a == null) return;
        Animal copia = parque.duplicar(a.getId(), leerEntero("Nuevo ID: "));
        if (copia == null) System.out.println("Rechazado: el nuevo ID no es positivo o ya existe");
        else System.out.println("Animal duplicado: " + resumen(copia));
    }

    private static int contarCapacidades(Animal a) {
        int total = 0;
        if (a instanceof Volador) total++;
        if (a instanceof Nadador) total++;
        if (a instanceof Caminante) total++;
        if (a instanceof Trepador) total++;
        if (a instanceof Corredor) total++;
        if (a instanceof Buceador) total++;
        return total;
    }

    private static void variasCapacidades() {
        boolean hay = false;
        for (Animal a : parque.getAnimales()) {
            if (contarCapacidades(a) >= 2) {
                System.out.println(resumen(a) + ": " + contarCapacidades(a) + " capacidades");
                hay = true;
            }
        }
        if (!hay) System.out.println("No hay animales con varias capacidades");
    }

    private static void estadisticas() {
        ArrayList<Animal> lista = parque.getAnimales();
        System.out.println("Total de animales: " + lista.size());
        if (lista.isEmpty()) return; // evita dividir para cero

        HashMap<String, Integer> porTipo = new HashMap<>();
        int una = 0, dos = 0, tresOMas = 0;
        int sumaEdad = 0, sumaEnergia = 0, alimentaciones = 0;
        double sumaPeso = 0;
        Animal masPesado = lista.get(0);
        Animal masViejo = lista.get(0);

        for (Animal a : lista) {
            porTipo.put(a.obtenerTipoAnimal(), porTipo.getOrDefault(a.obtenerTipoAnimal(), 0) + 1);
            int c = contarCapacidades(a);
            if (c == 1) una++;
            if (c == 2) dos++;
            if (c >= 3) tresOMas++;
            sumaEdad += a.getEdad();
            sumaPeso += a.getPeso();
            sumaEnergia += a.getEnergia();
            alimentaciones += a.getCantidadAlimentos();
            if (a.getPeso() > masPesado.getPeso()) masPesado = a;
            if (a.getEdad() > masViejo.getEdad()) masViejo = a;
        }

        System.out.println("Por tipo: " + porTipo);
        System.out.println("Voladores: " + parque.getVoladores().size()
                + ", Nadadores: " + parque.getNadadores().size()
                + ", Caminantes: " + parque.getCaminantes().size()
                + ", Trepadores: " + parque.getTrepadores().size()
                + ", Corredores: " + parque.getCorredores().size()
                + ", Buceadores: " + parque.getBuceadores().size());
        System.out.println("Con 1 capacidad: " + una + ", con 2: " + dos + ", con 3 o más: " + tresOMas);
        System.out.printf("Promedio edad: %.2f, peso: %.2f, energía: %.2f%n",
                (double) sumaEdad / lista.size(), sumaPeso / lista.size(), (double) sumaEnergia / lista.size());
        System.out.println("Mayor peso: " + resumen(masPesado));
        System.out.println("Mayor edad: " + resumen(masViejo));
        System.out.println("Con energía menor a 20:");
        for (Animal a : lista) {
            if (a.getEnergia() < 20) System.out.println("  " + resumen(a));
        }
        System.out.println("Total de alimentaciones: " + alimentaciones);
    }
}
