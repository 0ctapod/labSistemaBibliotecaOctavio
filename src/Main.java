public class Main {

    public static void main(String[] args) {

        SistemaBiblioteca biblioteca = new SistemaBiblioteca();

        Libro libro1 = new Libro("LIB-001", "El programador", 1999, true, "Andrew Hunt y David Thomas", "978-0201616224");

        Libro libro2 = new Libro("LIB-002", "1984", 1949, true, "Gabriel García Márquez", "978-844501277");

        Revista revista1 = new Revista("REV-101", "National Geographic - Especial Oceanos", 2021, true, 45, "Naturaleza");

        Revista revista2 = new Revista("REV-102", "Revista Nintendo", 2004, true, 7, "Videojuegos");

        biblioteca.registrarMaterial(libro1);
        biblioteca.registrarMaterial(libro2);
        biblioteca.registrarMaterial(revista1);
        biblioteca.registrarMaterial(revista2);

        System.out.println();
        System.out.println("===== Biblioteca decodificando el Mundo =====");
        System.out.println();

        System.out.println("Materiales registrados:");
        biblioteca.mostrarCatalogo();

        System.out.println();

        System.out.println("Buscando un material por codigo...");
        Material materialBuscado = biblioteca.buscarMaterial("LIB-002");

        if (materialBuscado != null) {
            System.out.println("Material encontrado: ");
            materialBuscado.mostrarInfo();
        } else {
            System.out.println("No se encontraron coincidencias");
        }

        System.out.println();

        System.out.println("busqueda con un codigo inventado:");
        Material materialInventado = biblioteca.buscarMaterial("CODIGO-INVENTADO");

        if (materialInventado != null) {
            materialInventado.mostrarInfo();
        } else {
            System.out.println("No se encontraron coincidencias.");
        }

        System.out.println();

        System.out.println("Simulando que se presto el libro2");
        libro2.setDisponible(false);

        biblioteca.agregarEspera("LIB-002", "Octavio");
        biblioteca.agregarEspera("LIB-002", "Oscar");
        biblioteca.agregarEspera("LIB-002", "David");

        biblioteca.mostrarListaEspera("LIB-002");

        System.out.println();

        System.out.println("2 veces Siguiente en espera:");
        System.out.println("Primero sale: " + biblioteca.siguienteEnEspera("LIB-002"));
        System.out.println("Luego sale: " + biblioteca.siguienteEnEspera("LIB-002"));

        System.out.println();

        System.out.println("Lista de espera actualizada:");
        biblioteca.mostrarListaEspera("LIB-002");

        System.out.println();

        System.out.println("Registrando miembros de la biblioteca:");

        boolean registro1 = biblioteca.registrarMiembro("Octavio");
        boolean registro2 = biblioteca.registrarMiembro("Valentina");
        boolean registro3 = biblioteca.registrarMiembro("Mateo");
        boolean registroRepetido = biblioteca.registrarMiembro("Octavio");

        System.out.println("Octavio registrado: " + registro1);
        System.out.println("Valentina registrada: " + registro2);
        System.out.println("Mateo registrado: " + registro3);
        System.out.println("Intentar registrar otra vez a Octavio: " + registroRepetido);

        System.out.println();

        System.out.println("Verificando membresías:");
        System.out.println("¿Octavio tiene membresía activa? " + biblioteca.tieneMembresia("Octavio"));
        System.out.println("¿Camila tiene membresía activa? " + biblioteca.tieneMembresia("Camila"));

        System.out.println();

        System.out.println("Estado final del catálogo:");
        biblioteca.mostrarCatalogo();
    }
}
