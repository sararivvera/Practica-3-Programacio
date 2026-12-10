package Categories;

public class Traumatologia extends Pacient{
    private String zonaLesionada;
    private int diesDesDeLesio;
    private final static double PUNTS_EXTRA = 0.0;

    public Traumatologia(String codi, String nom, int edat, boolean alergiaMedicament, String zonaLesionada){
        super(codi, nom, edat, alergiaMedicament);
        this.zonaLesionada = zonaLesionada;
        this.diesDesDeLesio = 0;
    }
     @Override
    protected double calcularPuntsExtra() {
        return PUNTS_EXTRA;
    }

    public String getzonaLesionada(){
        return this.zonaLesionada;
    }

    public int getDiesDesDeLesio() {
        return diesDesDeLesio;
    }
    
    @Override 
    public String getEspecialitat() {
        return "Traumatologia";
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Traumatologia: Zona lesionada: " + zonaLesionada + ", Dies des de la lesió: " + diesDesDeLesio;
    }

    @Override
    public Pacient copia() {
        return new Traumatologia (this.getCodi(), this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getzonaLesionada());
    }
}
