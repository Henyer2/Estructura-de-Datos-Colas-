package colas;
import java.util.Scanner;
public class ColaSimple {
    char[] cola;
    boolean[] eliminado;
    int size, maxSize;

    public ColaSimple(int maxSize) {
        cola = new char[maxSize];
        eliminado = new boolean[maxSize];
        size = 0;
        this.maxSize = maxSize;
    }

    public void insertar(char dato) {
        if (size >= maxSize) {
            boolean todosEliminados = true;
            for (boolean b : eliminado) {
                if (!b) {
                    todosEliminados = false;
                    break;
                }
            }
            if (todosEliminados) {
                cola = new char[maxSize];
                eliminado = new boolean[maxSize];
                size = 0;
            } else {
                System.out.println("La cola está llena.");
                return;
            }
        }
        cola[size] = dato;
        eliminado[size] = false;
        size++;
        imprimir();
    }

    public Character eliminar() {
        for (int i = 0; i < size; i++) {
            if (!eliminado[i]) {
                char dato = cola[i];
                eliminado[i] = true;
                imprimir();
                return dato;
            }
        }
        System.out.println("La cola está vacía.");
        return null;
    }

public void imprimir() {
    System.out.println("La cola es: ");
    for (int i = 0; i < size; i++) {
        if (!eliminado[i]) {
            System.out.print(cola[i] + " ");
        } else {
            System.out.print("_ ");
        }
    }
    System.out.println();
    
    for (int i = 0; i < size; i++) {
        if (!eliminado[i]) {
            System.out.print(i + " ");
        } else {
            System.out.print("  "); 
        }
    }
    System.out.println();
}


    public static void main(String[] args) {
        ColaSimple cola = new ColaSimple(5); 
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("MENU");
            System.out.println("1: Insertar");
            System.out.println("2: Eliminar");
            System.out.println("3: Salir");
            int opcion = sc.nextInt();
            if (opcion == 1) {
                System.out.println("Ingrese el elemento a insertar:");
                char elemento = sc.next().charAt(0);
                cola.insertar(elemento);
            } else if (opcion == 2) {
                Character elemento = cola.eliminar();
                if (elemento == null) {
                    System.out.println("No se pudo eliminar el elemento.");
                } else {
                    System.out.println("El elemento eliminado es: " + elemento);
                }
            } else if (opcion == 3) {
                break;
            } else {
                System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
    }
}
