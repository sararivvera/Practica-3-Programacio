package Categories;
public class Cardiologia extends Pacient {

    private int minutsSimptomes;

    public Cardiologia(String codi, String nom, int edat, boolean alergiaMedicament,
                              int minutsSimptomes) {
        super(codi, nom, edat, alergiaMedicament);
        this.minutsSimptomes = minutsSimptomes;
                              }
  
        protected double calcularPuntsExtra() {
        return (minutsSimptomes / 5) * 0.1;
    }
    
    public String getEspecialitat() {
        return "cardiologia";
    }

    public int getMinutsSimptomes() {
        return minutsSimptomes;
    }

    public String toString() {
        return super.toString() + " | Minuts símptomes: " + minutsSimptomes;
    }

    @Override
    public Pacient copia() {
        return new Cardiologia (this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getminIniciSimptomes());
    }
}


