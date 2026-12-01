import java.io.*;
import java.net.*;

public class Cliente{
    public static void main(String[] args) {
        final int PUERTO = 5002;

        try (Socket s = new Socket("localhost", PUERTO);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(s.getInputStream()));
             PrintWriter out = new PrintWriter(
                     s.getOutputStream(), true);
             BufferedReader teclado = new BufferedReader(
                     new InputStreamReader(System.in))) {

            System.out.println("Conectado al juego 'Adivina el número'.");
            System.out.println("He pensado un número entre 1 y 100. Adivínalo.");

            String linea;
            while ((linea = teclado.readLine()) != null) {
                out.println(linea);
                String respuesta = in.readLine();
                System.out.println(respuesta);

                if (respuesta.startsWith("CORRECTO")) {
                    System.out.println("¡Enhorabuena!");
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}