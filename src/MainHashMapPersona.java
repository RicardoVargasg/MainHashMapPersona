import java.util.HashMap;
import java.util.Scanner;

public class MainHashMapPersona {

    public static void main(String[] args) {

        HashMap<String, Integer> personas = new HashMap<>();

        personas.put("Valeria", 19);
        personas.put("Ivan", 22);
        personas.put("Sergio", 33);
        personas.put("Diana", 21);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce el nombre de la persona: ");
        String nombre = scanner.nextLine();

        if (personas.containsKey(nombre)) {
            System.out.println("La edad de " + nombre + " es: " + personas.get(nombre) + " años.");
        } else {
            System.out.println("La persona no está en el HashMap.");
        }

        scanner.close();
    }
}

