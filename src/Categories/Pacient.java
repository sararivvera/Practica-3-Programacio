public class Pacient{
    private String nom;
    private int edat;
    private boolean alergia;

    public Pacient(String nom, int edat, boolean alergia){
        this.nom = nom;
        this.edat = edat;
        this.alergia = alergia;
    }

    public Pacient copia(){
        Pacient duplicat = new Pacient(this.nom, this.edat, this.alergia);
        return duplicat;
    }

    public String getNom(){
        return this.nom;
    }

    public int getEdat(){
        return this.edat;
    }

    public boolean getAlergia(){
        return this.alergia;
    }

    public double grauUrgencia(){
        double grauUrgencia = edat/20;
        return grauUrgencia;
    }

}