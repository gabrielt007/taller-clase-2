import java.util.Scanner;
public class taylor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa que caso quieres tomar: \n1.FOR\n2.WHILE\n3.IF");
        int opcion = sc.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("Ingrese el numero:");
                int num = sc.nextInt();
                for (int i = 1; i <= num; i++) {
                    int producto = num * i;
                    System.out.println(num + " * " + i + " = " + producto);
                }
                break;
            case 2:
                String clave1 = "gabot007";
                String clave = "";
                while (clave.equals(clave1)==false) {
                    System.out.println("Introduzca el clave:");
                    clave = sc.next();
                    if(clave.equals(clave)){
                        System.out.println("El clave ingresado es correcto");
                    }else{
                        System.out.println("El clave ingresado es incorrecto");
                    }
                }
                break;
            case 3:
                String clave12 = "gabot007";
                String ssclav = "";
                    System.out.println("Introduzca el clave:");
                    ssclav = sc.next();
                    if(clave12.equals(ssclav)){
                        System.out.println("El clave ingresado es correcto");
                    }else{
                        System.out.println("El clave ingresado es incorrecto");
                    }
                    break;
            default:

                break;
        }
    }
}
