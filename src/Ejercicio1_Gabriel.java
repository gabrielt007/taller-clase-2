import java.util.Scanner;
public class Ejercicio1_Gabriel {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x;
        double vl2;
        char pp ;
        String saludo;
        boolean q;

        System.out.println("Ingresa un valor entero: ");
        x = sc.nextInt();
        System.out.println("Ingresa un valor decimal: ");
        vl2 = sc.nextDouble();
        sc.nextLine();
        System.out.println("ingresa un valor booleano: ");
        q = sc.nextBoolean();
        System.out.println("Ingresa un caracter: ");
        pp = sc.next().charAt(0);
        sc.nextLine();
        System.out.println("Ingresa una palabra: ");
        saludo = sc.nextLine();
        System.out.println("Valor entero: "+x);
        System.out.println("Valor decimal: "+vl2);
        System.out.println("Caracter: "+pp);
        System.out.println("Hola "+saludo);
        System.out.println("Valor booleano: "+q);
    }
}
