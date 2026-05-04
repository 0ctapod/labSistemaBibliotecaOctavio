import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SistemaBiblioteca {

    private Map<String, Material> catalogo;
    private Map<String, List<String>> listaEspera;
    private Set<String> miembros;

    public SistemaBiblioteca() {
        catalogo = new HashMap<>();
        listaEspera = new HashMap<>();
        miembros = new HashSet<>();
    }

    public void registrarMaterial(Material m) {
        catalogo.put(m.getCodigo(), m);
    }

    public Material buscarMaterial(String codigo) {
        return catalogo.get(codigo);
    }

    public void mostrarCatalogo() {
        System.out.println("=== CATALOGO DE LA BIBLIOTECA ===");

        for (Map.Entry<String, Material> entrada : catalogo.entrySet()) {
            System.out.print("Codigo: " + entrada.getKey() + " | ");
            entrada.getValue().mostrarInfo();
        }
    }

    public void agregarEspera(String codigoMaterial, String usuario) {
        if (!listaEspera.containsKey(codigoMaterial)) {
            listaEspera.put(codigoMaterial, new ArrayList<>());
        }

        listaEspera.get(codigoMaterial).add(usuario);
    }

    public String siguienteEnEspera(String codigoMaterial) {
        List<String> lista = listaEspera.get(codigoMaterial);

        if (lista == null || lista.isEmpty()) {
            return null;
        }
        return lista.remove(0);
    }

    public boolean registrarMiembro(String usuario) {
        return miembros.add(usuario);
    }

    public boolean tieneMembresia(String usuario) {
        return miembros.contains(usuario);
    }

    public void mostrarListaEspera(String codigoMaterial) {
        List<String> lista = listaEspera.get(codigoMaterial);

        if (lista == null || lista.isEmpty()) {
            System.out.println("No hay usuarios en espera para el material " + codigoMaterial);
            return;
        }

        System.out.println("Lista de espera para " + codigoMaterial + ":");

        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i));
        }
    }
}
