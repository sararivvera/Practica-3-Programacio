package Categories;

// git commit -a -m "lo que hagi canviat", en Terminal, New Terminal
public class Ginecologia extends Pacient {
    //me surt que ginecologia no pot ser instanciada, perque es una classe abstracta, pero no ho es, i no se com fer que ho sigui, perque si ho poso com a abstracta no puc instanciar-la a la classe Hospital, fico control + . i add unimplemented methods
    private boolean primerFill;
    private boolean diabetisGestacional;
    private final static double PUNTS_PRIMER_FILL = 0.3;
    private final static double PUNTS_DIABETIS_GESTACIONAL = 0.5;

    public Ginecologia(String codi, String nom, int edat, boolean alergiaMedicament, boolean primerFill, boolean diabetisGestacional) {
        super(codi, nom, edat, alergiaMedicament);
        this.primerFill = primerFill;
        this.diabetisGestacional = diabetisGestacional;
    }

    public boolean getprimerFill() {
        return this.primerFill;
    }

    public boolean getdiabetisGestacional() {
        return this.diabetisGestacional;
    }

    @Override
    public Pacient copia() {
        return new Ginecologia(this.getCodi(), this.getNom(),this.getEdat(), this.getAlergiaMedicament(),this.getprimerFill(), this.getdiabetisGestacional());
    }

    @Override
    protected double calcularPuntsExtra() {
        double puntsExtra = 0.0;
        if (primerFill) {
            puntsExtra += PUNTS_PRIMER_FILL;
        }
        if (diabetisGestacional) {
            puntsExtra += PUNTS_DIABETIS_GESTACIONAL;
        }
        return puntsExtra;
    }

    @Override
    public String getEspecialitat() {
        return "Ginecologia";
    }

    @Override
    public String toString() {
        return super.toString() + " | Ginecologia: Primer fill: " + primerFill + ", Diabetis gestacional: " + diabetisGestacional;
    }
}
