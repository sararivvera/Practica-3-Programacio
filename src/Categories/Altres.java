package Categories;

public class Altres extends Pacient{
    //li fico control + . per afegir metodes inadherits
    private String explicacioPacient;
    private final static double PUNTS_EXPLICACIO = 0.0;

    public Altres(String codi, String nom, int edat, boolean alergiaMedicament, String explicacioPacient){
        super(codi, nom, edat, alergiaMedicament);
        this.explicacioPacient = explicacioPacient;
    }
    
    public String getexplicacioPacient(){
        return this.explicacioPacient;
    }


    @Override
    public Pacient copia() {
        return new Altres (this.getCodi(), this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getexplicacioPacient());
    }

    @Override
    protected double calcularPuntsExtra() {
       return PUNTS_EXPLICACIO;
    }

    @Override
    public String getEspecialitat() {
        return "Altres";
    }

    @Override
    public String toString() {
        return super.toString() + " | Altres: " + explicacioPacient;
    }
}
