import java.util.Scanner;
public class App{
    public static void esPar(int numero) {
        if (numero % 2 != 0) {
            throw new IllegalArgumentException("Me parece que su numero es impar, le invito a que reflexione sobre su decision y vuelva a intentarlo");
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Haber... ponga un número para ver si es par:");
            esPar(sc.nextInt());
            System.out.println("Dejeme decirle que su número es par, felicidades!\n");
        } catch (IllegalArgumentException e) {
            System.out.println("Repampanos!! " + e.getMessage() + "\n");
        }
    }
}    