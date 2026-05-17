/**
 * Clase principal para probar la clase genérica Diccionario
 */
public class Main {
    /**
     * Método main para probar la clase con un diccionario español-inglés
     */
    public static void main(String[] args) {
        // Crear un diccionario de español a inglés
        Diccionario<String, String> diccionarioEsEn = new Diccionario<>();

        // Agregar cinco palabras
        diccionarioEsEn.agregar("gato", "cat");
        diccionarioEsEn.agregar("perro", "dog");
        diccionarioEsEn.agregar("libro", "book");
        diccionarioEsEn.agregar("casa", "house");
        diccionarioEsEn.agregar("mesa", "table");

        System.out.println("=== Diccionario Español-Inglés ===");
        System.out.println("Palabras almacenadas: " + diccionarioEsEn.tamaño());
        System.out.println();

        // Traducir algunas palabras
        System.out.println("Traducciones:");
        System.out.println("gato -> " + diccionarioEsEn.traducir("gato"));
        System.out.println("perro -> " + diccionarioEsEn.traducir("perro"));
        System.out.println("libro -> " + diccionarioEsEn.traducir("libro"));
        System.out.println("casa -> " + diccionarioEsEn.traducir("casa"));
        System.out.println("mesa -> " + diccionarioEsEn.traducir("mesa"));
        System.out.println();

        // Probar con una palabra que no existe
        System.out.println("Palabra no encontrada:");
        System.out.println("árbol -> " + diccionarioEsEn.traducir("árbol"));
    }
}


