package Categories;

public class Cardiologia extends Pacient{
    private int minIniciSimptomes;

public Cardiologia(String nom, int edat, boolean alergiaMedicament, int minIniciSimptomes){
    super(nom, edat, alergiaMedicament);
    this.minIniciSimptomes = minIniciSimptomes;
}

}
