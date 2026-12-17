import java.util.Scanner;

//*************************
public class ComoTeLlamas {

        public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Como te llamas ?");
        String nombre = sc.nextLine();

        System.out.println("Hola " + nombre + " !Bienvenida a Java !!");

        sc.close();
        
 
    }
}
