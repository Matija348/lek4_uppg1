import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ange elevens namn: ");
        String namn = scanner.nextLine();

        System.out.print("Ange personnummer: ");
        String personnummer = scanner.nextLine();

        System.out.print("Ange email: ");
        String email = scanner.nextLine();

        System.out.print("Ange mobilnummer: ");
        String mobilnummer = scanner.nextLine();

        System.out.print("Ange klass: ");
        String klass = scanner.nextLine();

        System.out.print("Ange program: ");
        String program = scanner.nextLine();

        Elev elev1 = new Elev(namn, personnummer, email, mobilnummer, klass, program);
        elev1.skrivUtInfo();

        scanner.close();
    }
}
