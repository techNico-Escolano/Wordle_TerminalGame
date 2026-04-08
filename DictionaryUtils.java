import java.io.*;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;

public class DictionaryUtils {
    /**
     * Cargamos el diccionario con las palabras a adivinar para el Wordle.
     * @return Devuelve el Diccionario.
     */
    public static ArrayList<String> Diccionario() {

        String ruta = "C:\\Users\\niico\\Desktop\\DAM 25-26\\PROGRA\\diccionario.txt";
        File file = new File(ruta);
        ArrayList<String> diccionarioE = new ArrayList<>();
        FileReader fr = null;

        try {
            fr = new FileReader(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        BufferedReader br = new BufferedReader(fr);
        try {
            String linea;
            while ((linea = br.readLine()) != null) {
                diccionarioE.add(linea.trim().toUpperCase());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return diccionarioE;
    }

    /**
     *
     * @param palabra Palabra introducida por el usuario.
     * @param diccionario El archivo que contiene todas las palabras del juego.
     * @return Devuelve true si la palabra introducida por el usuario existe en el archivo.
     */
    public static boolean esPalabraValida(String palabra, ArrayList<String> diccionario){
        boolean palabraExistente = false;
        if(diccionario.contains(palabra)){
            palabraExistente = true;
        }
        return palabraExistente;
    }
    public static String seleccionarPalabraAleatoria(ArrayList<String> diccionario){
        Random random = new Random();
        int randomInt = random.nextInt(1000);
        String palabraSecreta = Diccionario().get(randomInt);
        return palabraSecreta;
    }
}
