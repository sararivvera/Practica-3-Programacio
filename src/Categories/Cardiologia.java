package Categories;
public class Cardiologia extends Pacient {

    private int minutsSimptomes;
    private final static double INTERVAL_MIN = 5.0;
    private final static double PUNTS_INTERVAL = 0.1;

    public Cardiologia(String codi,String nom, int edat, boolean alergiaMedicament,
                              int minutsSimptomes) {
        super(codi, nom, edat, alergiaMedicament);
        this.minutsSimptomes = minutsSimptomes;
                              }
  
        protected double calcularPuntsExtra() {
        return (minutsSimptomes / INTERVAL_MIN) * PUNTS_INTERVAL;
    }
    
    public String getEspecialitat() {
        return "Cardiologia";
    }

    public int getMinutsSimptomes() {
        return minutsSimptomes;
    }

    @Override 
    public String toString() {
        return super.toString() + " | Minuts símptomes: " + minutsSimptomes;
    }

    @Override
    public Pacient copia() {
        return new Cardiologia 
        (this.getCodi(), this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getMinutsSimptomes());
    }
}


