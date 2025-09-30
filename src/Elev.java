public class Elev {
    // Egenskaper för en elev
    private String namn;
    private String personnummer;
    private String email;
    private String mobilnummer;
    private String klass;
    private String program;

    // Konstruktor
    public Elev(String namn, String personnummer, String email, String mobilnummer, String klass, String program) {
        this.namn = namn;
        this.personnummer = personnummer;
        this.email = email;
        this.mobilnummer = mobilnummer;
        this.klass = klass;
        this.program = program;
    }

    // Metod för att skriva ut elevens information
    public void skrivUtInfo() {
        System.out.println("Elevinformation:");
        System.out.println("Namn: " + namn);
        System.out.println("Personnummer: " + personnummer);
        System.out.println("Email: " + email);
        System.out.println("Mobilnummer: " + mobilnummer);
        System.out.println("Klass: " + klass);
        System.out.println("Program: " + program);
    }
}
