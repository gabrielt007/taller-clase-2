import  java.util.Scanner;

public class Ejercicio2_Gabriel {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x=0;
        int y=0;

        System.out.println("Ingresa un valor");
        x = sc.nextInt();
        System.out.println("Ingresa un valor");
        y = sc.nextInt();
        int suma=x+y;
        int resta=y-x;
        int multiplicacion=y*x;
        int division=y/x;
        int modulo=y%x;
        System.out.println("Suma : "+suma);
        System.out.println("Resta : "+resta);
        System.out.println("Multiplicacion : "+multiplicacion);
        System.out.println("Division : "+division);
        System.out.println("Modulo : "+modulo);
    }
}

