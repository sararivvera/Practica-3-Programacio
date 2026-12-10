package Categories;
import java.io.Serializable;

public abstract class Pacient implements Serializable {

    private String codi;
    private String nom;
    private int edat;
    private boolean alergiaMedicament;
    private double grauUrgencia;
    private boolean urgenciaAssignada;
    private final static double MAX_GRAU_URGENCIA = 5.0;
    private final static double MIN_GRAU_URGENCIA = 0.0;

    public Pacient(String codi, String nom, int edat, boolean alergiaMedicament) {
        this.codi = codi;
        this.nom = nom;
        this.edat = edat;
        this.alergiaMedicament = alergiaMedicament;
        this.grauUrgencia = 0.0;
        this.urgenciaAssignada = false;
    }

    //CALCUL URGENCIA 

    private double normalitzarGrau(double grau) {
        double urg;
        if (grau < MIN_GRAU_URGENCIA) {
            urg = MIN_GRAU_URGENCIA;
        } else if (grau > MAX_GRAU_URGENCIA) {
            urg = MAX_GRAU_URGENCIA;
        } else {
            urg = grau;
        }
        return urg;
    }

    public void assignarUrgenciaCribratge() {
        double grau = (this.edat / 20.0) + calcularPuntsExtra();
        this.grauUrgencia = normalitzarGrau(grau);
        this.urgenciaAssignada = true;
    }

    public void incrementarUrgencia(double punts) {
        if (punts < 0.0) {
       try{ 
        throw new  IllegalArgumentException("Els punts d'increment no poden ser negatius.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("S'ha produït un error inesperat: " + e.getMessage());
        } catch (Throwable t) {
            System.out.println("S'ha produït un error crític: " + t.getMessage());
        }
        }
        this.grauUrgencia = normalitzarGrau(this.grauUrgencia + punts);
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

    public boolean getAlergiaMedicament() {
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

   public abstract Pacient copia();
}

