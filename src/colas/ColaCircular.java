package colas;
import java.util.Scanner;

public class ColaCircular {
    private int size;
    private char[] cola;
    private int frente, finalCola;

    public ColaCircular(int size) {
        this.size = size;
        cola = new char[size];
        frente = -1;
        finalCola = -1;
    }

    public void insertar(char data) throws Exception {
        if ((finalCola + 1) % size == frente) {
            throw new Exception("La cola está llena.");
        } else {
            if (frente == -1)
                frente = 0;
            finalCola = (finalCola + 1) % size;
            cola[finalCola] = data;
            System.out.println("Insertado " + data);
        }
    }

    public char eliminar() throws Exception {
        char temp;
        if (estaVacia()) {
            throw new Exception("La cola está vacía.");
        } else {
            temp = cola[frente];
            if (frente == finalCola)
                frente = finalCola = -1;
            else
                frente = (frente + 1) % size;
            System.out.println("Eliminado " + temp);
            return temp;
        }
    }

    public boolean estaVacia() {
        return frente == -1;
    }

    public void imprimir() {
    if (estaVacia()) {
        System.out.println("La cola está vacía.");
    } else {
        System.out.print("Los caracteres son: ");
        int i = frente;
        do {
            System.out.print(cola[i] + " ");
            i = (i + 1) % size;
        } while (i != (finalCola + 1) % size);
        System.out.println();

        System.out.print("       INDICE:      ");
        i = frente;
        do {
            System.out.print(i + " ");
            i = (i + 1) % size;
        } while (i != (finalCola + 1) % size);
        System.out.println();
    }
}


    public static void main(String[] args) {
        ColaCircular cola = new ColaCircular(4); 
        Scanner scanner = new Scanner(System.in);
        char opcion;
        do {
            System.out.println("Elige una opción:");
            System.out.println("1. Insertar");
            System.out.println("2. Eliminar");
            System.out.println("3. Salir");
            opcion = scanner.next().charAt(0);
            switch (opcion) {
                case '1':
                    System.out.println("Introduce un carácter para insertar:");
                    char c = scanner.next().charAt(0);
                    try {
                        cola.insertar(c);
                        cola.imprimir();
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case '2':
                    try {
                        cola.eliminar();
                        cola.imprimir();
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case '3':
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        } while (opcion != '3');
        scanner.close();
    }
}
