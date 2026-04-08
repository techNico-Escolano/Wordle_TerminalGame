import java.io.Console;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class WordleGame {
    /**
     * Lógica principal del juego.
     * @param args
     */
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> diccionario = DictionaryUtils.Diccionario();

        String palabraSecreta = DictionaryUtils.seleccionarPalabraAleatoria(diccionario);

        int maxIntentos = 6;
        ArrayList<String> intentos = new ArrayList<>();
        boolean esGanador = false;

        System.out.println("Adivina la palabra de " + palabraSecreta.length() + " letras.");

        while(intentos.size() < maxIntentos && !esGanador){
            System.out.println("\n Intento: " + (intentos.size() + 1) + " de 6:");
            System.out.print("Introduce una palabra: ");
            String intentoUsuario = sc.nextLine().toUpperCase();

            if(!WordleUtils.validarLongitud(intentoUsuario, palabraSecreta.length())){
                System.out.println("⚠ Error: La palabra debe tener una longitud de " + palabraSecreta.length() + " letras.");
                continue;
            }

            if(!DictionaryUtils.esPalabraValida(intentoUsuario, diccionario)){
                System.out.println("⚠ Error: La palabra no existe en el diccionario.");
                continue;
            }

            if (intentos.contains(intentoUsuario)){
                System.out.println("Ya has intentado esa palabra antes.");
                continue;
            }

            intentos.add(intentoUsuario);

            System.out.println("\n --- TUS INTENTOS ---");
            for (int i = 0; i < intentos.size(); i++) {
                ConsoleUtils.dibujarFila(intentos.get(i), palabraSecreta);
            }

            ConsoleUtils.dibujarTeclado(intentos, palabraSecreta);

            if (WordleUtils.esGanador(palabraSecreta, intentoUsuario)){
                esGanador = true;
            }

        }
        if (esGanador){
            System.out.println("ENHORABUENA, HAS GANADO. LA PALABRA ERA: " + palabraSecreta);
        } else {
            System.out.println("Lástima, has perdido, la palabra secreta era: " + palabraSecreta);
        }
    }
}
