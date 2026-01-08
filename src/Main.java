public class Main {
    public static void main(String[] args) {
        // Creo due rettangoli
        Rettangolo rett1 = new Rettangolo(5.0, 3.0);
        Rettangolo rett2 = new Rettangolo(7.0, 4.0);

        // Stampo un singolo rettangolo
        System.out.println("Test stampaRettangolo:");
        rett1.stampaRettangolo();

        // Stampo due rettangoli con somme
        System.out.println("\nTest stampaDueRettangoli:");
        Rettangolo.stampaDueRettangoli(rett1, rett2);
    }
}

class Rettangolo {
    // Attributi privati (incapsulamento)
    private double altezza;
    private double larghezza;

    // Costruttore
    public Rettangolo(double altezza, double larghezza) {
        this.altezza = altezza;
        this.larghezza = larghezza;
    }

    // Getter e Setter
    public double getAltezza() {
        return altezza;
    }

    public void setAltezza(double altezza) {
        this.altezza = altezza;
    }

    public double getLarghezza() {
        return larghezza;
    }

    public void setLarghezza(double larghezza) {
        this.larghezza = larghezza;
    }

    // Metodo per calcolare il perimetro
    public double calcolaPerimetro() {
        return 2 * (altezza + larghezza);
    }

    // Metodo per calcolare l'area
    public double calcolaArea() {
        return altezza * larghezza;
    }

    // Metodo stampaRettangolo
    public void stampaRettangolo() {
        System.out.println("Rettangolo:");
        System.out.println("Altezza: " + altezza);
        System.out.println("Larghezza: " + larghezza);
        System.out.println("Area: " + calcolaArea());
        System.out.println("Perimetro: " + calcolaPerimetro());
        System.out.println();
    }

    // Metodo stampaDueRettangoli
    public static void stampaDueRettangoli(Rettangolo r1, Rettangolo r2) {
        System.out.println("=== PRIMO RETTANGOLO ===");
        r1.stampaRettangolo();

        System.out.println("=== SECONDO RETTANGOLO ===");
        r2.stampaRettangolo();

        System.out.println("=== SOMMA ===");
        double sommaAree = r1.calcolaArea() + r2.calcolaArea();
        double sommaPerimetri = r1.calcolaPerimetro() + r2.calcolaPerimetro();

        System.out.println("Somma delle aree: " + sommaAree);
        System.out.println("Somma dei perimetri: " + sommaPerimetri);
    }
}