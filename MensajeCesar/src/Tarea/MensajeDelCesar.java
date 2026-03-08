package Tarea;

import java.util.Scanner;

import java.util.Scanner;

public class MensajeDelCesar {
	
	

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el texto: ");
        String texto = sc.nextLine();

        System.out.print("Introduce la clave (desplazamiento): ");
        int clave = sc.nextInt();

        String textoCifrado = cifrar(texto, clave);
        String textoDescifrado = cifrar(textoCifrado, -clave);

        System.out.println("Texto cifrado: " + textoCifrado);
        System.out.println("Texto descifrado: " + textoDescifrado);

        sc.close();
    }
    
    

    public static String cifrar(String texto, int clave) {
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            // Solo ciframos letras
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';

                // Aritmética modular
                int desplazado = (c - base + clave) % 26;

                // Si es negativo, lo ajustamos
                if (desplazado < 0) {
                    desplazado += 26;
                }

                resultado.append((char) (base + desplazado));
            } else {
                // Espacios y símbolos se mantienen
                resultado.append(c);
            }
        }
        

        return resultado.toString();
    }
}
