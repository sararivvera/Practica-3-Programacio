package Categories;
<<<<<<< HEAD
public class Traumatologia extends Pacient {

    private int diesDesDeLesio;
    private String zonaLesio;

  public PacientTraumatologia (String codi, String nom, int edat, boolean alergiaMedicament, String zonaLesio) {
        super(codi, nom, edat, alergiaMedicament);
        this.zonaLesio = zonaLesio;
        this.diesDesDeLesio = 0; // Inicialment, els dies des de la lesió es consideren 0
    }

    @Override
    protected double calcularPuntsExtra() {
        return (diesDesDeLesio / 10) * 0.2;
    }

    @Override
    public String getEspecialitat() {
        return "traumatologia";
    }

    public String getZonaLesio() {
        return zonaLesio;
    }

    public int getDiesDesDeLesio() {
        return diesDesDeLesio;
    }

    @Override
    public String toString() {
        return super.toString() + " | Dies des de la lesió: " + diesDesDeLesio + " | Zona lesió: " + zonaLesio;
    }
    
}
=======

public class Traumatologia extends Pacient{
    private String zonaLesionada;

    public Traumatologia(String nom, int edat, boolean alergiaMedicament, String zonaLesionada){
        super(nom, edat, alergiaMedicament);
        this.zonaLesionada = zonaLesionada;
    }

    public String getzonaLesionada(){
        return this.zonaLesionada;
    }

    @Override
    public Pacient copia() {
        return new Traumatologia (this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getzonaLesionada());
    }
}
>>>>>>> origin/denise
