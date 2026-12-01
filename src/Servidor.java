import java.io.*;
import java.net.*;
import java.util.Random;

public class Servidor {
    public static void main(String[] args) {
        final int PUERTO = 5002;

        try (ServerSocket ss = new ServerSocket(PUERTO)) {
            System.out.println("Servidor 'Adivina el número' en puerto " + PUERTO);

            while (true) {
                try (Socket s = ss.accept();
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(s.getInputStream()));
                     PrintWriter out = new PrintWriter(
                             s.getOutputStream(), true)) {

                    int secreto = new Random().nextInt(100) + 1;
                    int intentos = 0;
                    System.out.println("Nuevo cliente. Número secreto: " + secreto);

                    String linea;
                    while ((linea = in.readLine()) != null) {
                        intentos++;
                        int numero;
                        try {
                            numero = Integer.parseInt(linea);
                        } catch (NumberFormatException e) {
                            out.println("ERROR: introduce un número");
                            continue;
                        }

                        if (secreto > numero) {
                            out.println("MAYOR");
                        } else if (secreto < numero) {
                            out.println("MENOR");
                        } else {
                            out.println("CORRECTO " + intentos);
                            System.out.println("Cliente acertó en " + intentos + " intentos.");
                            break;
                        }
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}