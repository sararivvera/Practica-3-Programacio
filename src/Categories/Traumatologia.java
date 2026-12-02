package Categories;
public class Traumatologia extends Pacient{
    private String zonaLesionada;
    private int diesDesDeLesio;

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
    
    @Override
    protected double calcularPuntsExtra() {
        return (diesDesDeLesio / 10) * 0.2;
    }

    @Override
    public String getEspecialitat() {
        return "traumatologia";
    }

    public int getDiesDesDeLesio() {
        return diesDesDeLesio;
    }

    @Override
    public String toString() {
        return super.toString() + " | Dies des de la lesió: " + diesDesDeLesio + " | Zona lesió: " + zonaLesionada;
    }
}

