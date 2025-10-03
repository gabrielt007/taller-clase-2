import java.util.Scanner;
public class Bucle_clase2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero:");
        int num = sc.nextInt();
       for (int i = 1; i <= num; i++) {
           int producto = num * i;
           System.out.println(num + " * " + i + " = " + producto);
       }
    }
}
