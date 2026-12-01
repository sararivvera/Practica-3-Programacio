package Categories;

public class Ginecologia extends Pacient{
    private boolean primerFill;
    private diabetisGestacional;

    public Ginecologia(String nom, int edat, boolean alergiaMedicament, boolean primerFill, boolean diabetisGestacional){
        super(nom, edat, alergiaMedicament);
        this.primerFill = primerFill;
        this.diabetisGestacional = diabetisGestacional;
    }
}