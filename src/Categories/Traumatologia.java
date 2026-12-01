package Categories;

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