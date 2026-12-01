package Categories;

public class Altres extends Pacient{
    private String explicacioPacient;

    public Altres(String nom, int edat, boolean alergiaMedicament, String explicacioPacient){
        super(nom, edat, alergiaMedicament);
        this.explicacioPacient = explicacioPacient;
    }

    public String getexplicacioPacient(){
        return this.explicacioPacient;
    }

    @Override
    public Pacient copia() {
        return new Altres (this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getexplicacioPacient());
    }
}
}