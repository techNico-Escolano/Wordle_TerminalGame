import java.util.ArrayList;
import java.util.Arrays;

public class ConsoleUtils {
    //definimos los colores con variables para hacerlo mas sencillo
    static final String verde = "\033[42m";
    static final String amarillo = "\033[43m";
    static final String gris = "\033[47m";
    static final String reiniciarColor = "\033[0m";

    /**
     * Dibuja la fila en la terminal con la palabra introducida por el usuario.
     * @param intento Palabra introducida por el usuario.
     * @param palabraSecreta Palabra secreta elegida al azar a adivinar por el usuario.
     */
    public static void dibujarFila(String intento, String palabraSecreta) {
        String colores[] = new String[intento.length()];
        char[] copia = palabraSecreta.toCharArray();

        //verde, si lo encuentra en la palabra, lo pinta y lo sustituye en la copia por un asterisco para no repetir
        for (int i = 0; i < intento.length(); i++) {
            char letraIntento = intento.charAt(i);

            if (letraIntento == copia[i]) {
                colores[i] = verde;
                copia[i] = '*';
            }
        }
        //recorremos el intento del usuario
        for (int i = 0; i < intento.length(); i++) {
            if (colores[i] != null) continue;

            char letraIntento = intento.charAt(i);
            boolean esAmarillo = false;

            for (int j = 0; j < copia.length; j++) {
                if (copia[j] == letraIntento) {
                    colores[i] = amarillo;
                    copia[j] = '*';
                    esAmarillo = true;
                    break;
                }
            }
            if (!esAmarillo) {
                colores[i] = gris;
            }
        }
        for (int i = 0; i < intento.length(); i++) {
            System.out.print("╔═════╗");
        }
        System.out.println();
        for (int i = 0; i < intento.length(); i++) {
            System.out.print("║" + colores[i] + "  " + intento.charAt(i) + "  " + reiniciarColor + "║");
        }
        System.out.println();
        for (int i = 0; i < intento.length(); i++) {
            System.out.print("╚═════╝");
        }
        System.out.println();
    }

    /**
     * Dibuja el teclado en formato QWERTY en la terminal.
     * @param intentos Número de intentos del usuario.
     * @param palabraSecreta Palabra secreta elegida al azar a adivinar por el usuario
     */
    public static void dibujarTeclado(ArrayList<String> intentos, String palabraSecreta) {
        ArrayList<String> filas = new ArrayList<>();
        filas.add("QWERTYUIOP");
        filas.add("ASDFGHJKLÑ");
        filas.add("ZXCVBNM");
        System.out.println("\n --- TECLADO ---");
        System.out.println("*".repeat(60));

        for (int i = 0; i < filas.size(); i++) {
            String filaActual = filas.get(i);

            for (int j = 0; j < filaActual.length(); j++) {
                char letra = filaActual.charAt(j);
                String color = reiniciarColor;

                boolean existeEnSecreta = false;
                for (int k = 0; k < palabraSecreta.length(); k++) {
                    if (palabraSecreta.charAt(k) == letra) {
                        existeEnSecreta = true;
                        break;
                    }
                }
                boolean esVerde = false;
                boolean letraUsada = false;

                for (String intento : intentos) {
                    for (int l = 0; l < intento.length(); l++) {
                        if (intento.charAt(l) == letra) {
                            letraUsada = true;
                            if (palabraSecreta.charAt(l) == letra) {
                                esVerde = true;
                            }
                        }
                    }
                    if (esVerde) {
                        color = verde;
                    } else if (existeEnSecreta && letraUsada) {
                        color = amarillo;
                    } else if (letraUsada) {
                        color = gris;
                    }
                }
                System.out.print( " * "+ color + " " + letra + " " + reiniciarColor);
            }
            System.out.println();
        }
        System.out.println("*".repeat(60));

    }
}