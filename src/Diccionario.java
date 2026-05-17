import java.util.HashMap;
import java.util.Map;

/**
 * Clase genérica Diccionario que almacena pares de palabras origen-traducción
 * @param <P> Tipo de la palabra origen
 * @param <T> Tipo de la traducción
 */
public class Diccionario<P, T> {
    private Map<P, T> mapaTraduciones;

    /**
     * Constructor que inicializa el mapa de traducciones
     */
    public Diccionario() {
        this.mapaTraduciones = new HashMap<>();
    }

    /**
     * Agrega una palabra y su traducción al diccionario
     * @param palabra La palabra origen (clave)
     * @param traduccion La traducción (valor)
     */
    public void agregar(P palabra, T traduccion) {
        mapaTraduciones.put(palabra, traduccion);
    }

    /**
     * Traduce una palabra del idioma origen al destino
     * @param palabra La palabra a traducir
     * @return La traducción si existe, o null si no se encuentra
     */
    public T traducir(P palabra) {
        return mapaTraduciones.get(palabra);
    }

    /**
     * Retorna la cantidad de palabras en el diccionario
     * @return Número de palabras almacenadas
     */
    public int tamaño() {
        return mapaTraduciones.size();
    }
}

