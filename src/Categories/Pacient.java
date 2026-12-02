package Categories;
public abstract class Pacient  {

    private String codi;
    private String nom;
    private int edat;
    private boolean alergiaMedicament;
    private double grauUrgencia;
    private boolean urgenciaAssignada;

    public Pacient(String codi, String nom, int edat, boolean alergiaMedicament) {
        this.codi = codi;
        this.nom = nom;
        this.edat = edat;
        this.alergiaMedicament = alergiaMedicament;
        this.grauUrgencia = 0.0;
        this.urgenciaAssignada = false;
    }

    //CALCUL URGENCIA 

    public void assignarUrgenciaCribratge() {
        double grau = (this.edat / 20.0) + calcularPuntsExtra();
      //  this.grauUrgencia = normalitzarGrau(grau);
        this.urgenciaAssignada = true;
    }

    public void incrementarUrgencia(double punts) {
        if (punts < 0.0) {
            throw new IllegalArgumentException("Els punts d'increment no poden ser negatius.");
        }
    //   this.grauUrgencia = normalitzarGrau(this.grauUrgencia + punts);
        this.urgenciaAssignada = true;
    }


    protected abstract double calcularPuntsExtra();

   
    public abstract String getEspecialitat();

    public String getCodi() {
        return codi;
    }

    public String getNom() {
        return nom;
    }

    public int getEdat() {
        return edat;
    }

    public boolean isAlergiaMedicament() {
        return alergiaMedicament;
    }

    public double getGrauUrgencia() {
        return grauUrgencia;
    }

    public boolean isUrgenciaAssignada() {
        return urgenciaAssignada;
    }

    @Override
    public String toString() {
        String estatUrgencia = urgenciaAssignada
                ? String.format("%.2f", grauUrgencia)
                : "Pendent de cribratge";
        return "[" + codi + "] " + nom + " | Edat: " + edat
                + " | Especialitat: " + getEspecialitat()
                + " | Al·lèrgia: " + (alergiaMedicament ? "Si" : "No")
                + " | Urgència: " + estatUrgencia;
    }

    //FER METODE ABSTRACTE COPIA PERQUE NO CALGUI DISCRIMINAR QUINA CLASE DE FILL ES PER GUARDAR LA INFORMACIO DE LA CATEGORIA

}

