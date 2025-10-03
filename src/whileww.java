import java.util.Scanner;
public class whileww {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clave1 = "gabot007";
        String clave = "";
        while (clave.equals(clave1)==false) {
            System.out.println("Introduzca el clave:");
            clave = sc.next();
            if(clave.equals(clave)){
                System.out.println("El clave ingresado es correcto");
            }else{
                System.out.println("El clave ingresado es incorrecto");
            }}
    }
}
