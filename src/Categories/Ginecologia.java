package Categories; // Defineix el paquet al qual pertany la classe Ginecologia

public class Ginecologia extends Pacient { // Defineix la classe Ginecologia que hereta de la classe Pacient, representant un pacient amb especialitat en ginecologia
    private boolean primerFill;
    private boolean diabetisGestacional;
    private final static double PUNTS_PRIMER_FILL = 0.3;
    private final static double PUNTS_DIABETIS_GESTACIONAL = 0.5;

    public Ginecologia(String codi, String nom, int edat, boolean alergiaMedicament, boolean primerFill, boolean diabetisGestacional) { // Constructor de la classe Ginecologia que inicialitza els atributs amb els valors proporcionats com a paràmetres, cridant al constructor de la classe pare Pacient per inicialitzar els atributs heretats
        super(codi, nom, edat, alergiaMedicament);
        this.primerFill = primerFill;
        this.diabetisGestacional = diabetisGestacional;
    }

    public boolean getprimerFill() { // Mètode públic per obtenir si el pacient és el primer fill, retornant el valor de l'atribut primerFill
        return this.primerFill;
    }

    public boolean getdiabetisGestacional() { //Mètode públic per obtenir si el pacient té diabetis gestacional
        return this.diabetisGestacional;
    }

    @Override //Sobreescrivim el metode de copia per aquesta classe Ginecologia
    public Pacient copia() { //Mètode que fa una copia d'un pacient per afegir-la a la llista de pacients  
        return new Ginecologia(this.getCodi(), this.getNom(),this.getEdat(), this.getAlergiaMedicament(),this.getprimerFill(), this.getdiabetisGestacional());
    }
 
    @Override 
    protected double calcularPuntsExtra() { // Mètode protegit que retorna els punts extra específics de la especialitat Ginecologia, calculats en funció de si tenen un fill o diabetis
        double puntsExtra = 0.0;
        if (primerFill) {
            puntsExtra += PUNTS_PRIMER_FILL;
        }
        if (diabetisGestacional) {
            puntsExtra += PUNTS_DIABETIS_GESTACIONAL;
        }
        return puntsExtra;
    }

    @Override // Mètode públic que retorna el nom de l'especialitat del pacient, que en aquest cas és "Ginecologia"
    public String getEspecialitat() {
        return "Ginecologia";
    }

    @Override //Sobreescriu el toString de la classe Pacient amb les dades de Ginecologia
    public String toString() { //Mètode per obtenir el toString sobreescrit de la especialitat Ginecologia i els seus atributs
        return super.toString() + " | Ginecologia: Primer fill: " + primerFill + ", Diabetis gestacional: " + diabetisGestacional;
    }
}
