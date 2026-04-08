public class WordleUtils {
    /**
     * Valida la longitud de la palabra introducida por el usuario
     * @param palabra Palabra introducida por el usuario
     * @param longitudEsperada Longitud de la palabra secreta.
     * @return Si la longitud de la palabra introducida es de la longitudEsperada, devuelve coincide
     */
    public static boolean validarLongitud(String palabra, int longitudEsperada){
        boolean coincide = false;
        if (palabra.length() == longitudEsperada){
            coincide = true;
        }
        return coincide;
    }

    /**
     * Determina si la palabra introducida por el usuario es igual a la palabra secreta.
     * @param palabraSecreta Palabra secreta elegida aleatoriamente.
     * @param intento Palabra introducida por el usuario.
     * @return Devuelve true si la palabraSecreta es igual al intento del usuario
     */
    public static boolean esGanador(String palabraSecreta, String intento){
        boolean ganador = false;
        if(intento.equals(palabraSecreta)){
            ganador = true;
        }
        return ganador;
    }
}
