import java.util.Scanner;
public class FOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dato = 1234;
        System.out.println("Introduzca el numero:");
        int numero = sc.nextInt();
        if(numero==dato){
            System.out.println("El numero ingresado es correcto");
        }else{
            System.out.println("El numero ingresado es incorrecto");
        }
        String clave = "gabot007";
        System.out.println("Introduzca el clave:");
        clave = sc.next();
        if(clave.equals(clave)){
            System.out.println("El clave ingresado es correcto");
        }else{
            System.out.println("El clave ingresado es incorrecto");

        }
    }
}
