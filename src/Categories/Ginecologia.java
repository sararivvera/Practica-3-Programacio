package Categories;

public class Ginecologia extends Pacient{
    private boolean primerFill;
    private boolean diabetisGestacional;

    public Ginecologia(String nom, int edat, boolean alergiaMedicament, boolean primerFill, boolean diabetisGestacional){
        super (nom, edat, alergiaMedicament);
        this.primerFill = primerFill;
        this.diabetisGestacional = diabetisGestacional;
    }

    public boolean getprimerFill(){
        return this.primerFill;
    }

    public boolean getdiabetisGestacional(){
        return this.diabetisGestacional;
    }

    @Override
    public Pacient copia() {
        return new Ginecologia (this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getprimerFill(), this.getdiabetisGestacional());
    }
}