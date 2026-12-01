package Categories;

public class Traumatologia extends Pacient{
    private String zonaLesio;

    public Traumatologia(String nom, int edat, boolean alergiaMedicament, String zonaLesio){
        super(nom, edat, alergiaMedicament);
        this.zonaLesio = zonaLesio;
    }
}