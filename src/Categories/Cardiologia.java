package Categories; // Defineix el paquet al qual pertany la classe Cardiologia

public class Cardiologia extends Pacient { // Defineix la classe Cardiologia que hereta de la classe Pacient, representant un pacient amb especialitat en cardiologia

    private int minutsSimptomes;
    private final static double INTERVAL_MIN = 5.0;
    private final static double PUNTS_INTERVAL = 0.1;

    public Cardiologia(String codi,String nom, int edat, boolean alergiaMedicament, int minutsSimptomes) { // Constructor de la classe Cardiologia que inicialitza els atributs amb els valors proporcionats com a paràmetres, cridant al constructor de la classe pare Pacient per inicialitzar els atributs heretats
        super(codi, nom, edat, alergiaMedicament);
        this.minutsSimptomes = minutsSimptomes;
    }
  
    protected double calcularPuntsExtra() { // Mètode protegit que retorna els punts extra específics de la especialitat Cardiologia, calculats en funció dels minuts de símptomes del pacient
        return (minutsSimptomes / INTERVAL_MIN) * PUNTS_INTERVAL;
    }
    
    public String getEspecialitat() { // Mètode públic que retorna el nom de l'especialitat del pacient, que en aquest cas és "Cardiologia"
        return "Cardiologia";
    }

    public int getMinutsSimptomes() { // Mètode públic per obtenir els minuts de símptomes del pacient, retornant el valor de l'atribut minutsSimptomes
        return minutsSimptomes;
    }

    @Override  // Sobreescriu el mètode toString() de la classe Pacient per retornar una representació en forma de cadena de text de l'objecte Cardiologia, incloent informació sobre el codi, nom, edat, especialitat, al·lèrgies, estat d'urgència i minuts de símptomes
    public String toString() { // Sobreescriu el mètode toString() de la classe Pacient per retornar una representació en forma de cadena de text de l'objecte Cardiologia, incloent informació sobre el codi, nom, edat, especialitat, al·lèrgies, estat d'urgència i minuts de símptomes
        return super.toString() + " | Minuts símptomes: " + minutsSimptomes;
    }

    @Override // Sobreescriu el mètode abstracte copia() de la classe Pacient per crear i retornar una còpia de l'objecte Cardiologia actual, utilitzant el constructor de la classe Cardiologia amb els atributs de l'objecte actual
    public Pacient copia() { // Mètode públic que crea i retorna una còpia de l'objecte Cardiologia actual, utilitzant el constructor de la classe Cardiologia amb els atributs de l'objecte actual
        return new Cardiologia 
        (this.getCodi(), this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getMinutsSimptomes());
    }
}


