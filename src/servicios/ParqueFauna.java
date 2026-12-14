package servicios;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Volador;
import modelo.Animal;

import java.util.ArrayList;
import java.util.HashMap;

public class ParqueFauna {

    private ArrayList<Animal> animales = new ArrayList<>();
    private HashMap<Integer, Animal> animalesPorId = new HashMap<>();
    private ArrayList<Volador> voladores = new ArrayList<>();
    private ArrayList<Nadador> nadadores = new ArrayList<>();
    private ArrayList<Caminante> caminantes = new ArrayList<>();
    private ArrayList<Trepador> trepadores = new ArrayList<>();
    private ArrayList<Corredor> corredores = new ArrayList<>();
    private ArrayList<Buceador> buceadores = new ArrayList<>();

    // Devuelve false si el ID ya existe
    public boolean registrar(Animal a) {
        if (animalesPorId.containsKey(a.getId())) return false;
        animales.add(a);
        animalesPorId.put(a.getId(), a);
        clasificar(a);
        return true;
    }

    // instanceof pregunta si tiene la capacidad y luego se hace el casting
    private void clasificar(Animal a) {
        if (a instanceof Volador) voladores.add((Volador) a);
        if (a instanceof Nadador) nadadores.add((Nadador) a);
        if (a instanceof Caminante) caminantes.add((Caminante) a);
        if (a instanceof Trepador) trepadores.add((Trepador) a);
        if (a instanceof Corredor) corredores.add((Corredor) a);
        if (a instanceof Buceador) buceadores.add((Buceador) a);
    }

    public Animal buscarPorId(int id) {
        return animalesPorId.get(id);
    }

    public ArrayList<Animal> buscarPorNombre(String nombre) {
        ArrayList<Animal> encontrados = new ArrayList<>();
        for (Animal a : animales) {
            if (a.getNombre().equalsIgnoreCase(nombre)) encontrados.add(a);
        }
        return encontrados;
    }

    public boolean eliminar(int id) {
        Animal a = animalesPorId.remove(id);
        if (a == null) return false;
        animales.remove(a);
        voladores.remove(a);
        nadadores.remove(a);
        caminantes.remove(a);
        trepadores.remove(a);
        corredores.remove(a);
        buceadores.remove(a);
        return true;
    }

    // Devuelve null si no existe el original o el nuevo ID no sirve
    public Animal duplicar(int id, int nuevoId) {
        Animal original = buscarPorId(id);
        if (original == null || nuevoId <= 0 || animalesPorId.containsKey(nuevoId)) return null;
        Animal copia = original.copia();
        copia.setId(nuevoId);
        registrar(copia);
        return copia;
    }

    public ArrayList<Animal> getAnimales() { return animales; }
    public ArrayList<Volador> getVoladores() { return voladores; }
    public ArrayList<Nadador> getNadadores() { return nadadores; }
    public ArrayList<Caminante> getCaminantes() { return caminantes; }
    public ArrayList<Trepador> getTrepadores() { return trepadores; }
    public ArrayList<Corredor> getCorredores() { return corredores; }
    public ArrayList<Buceador> getBuceadores() { return buceadores; }
}
