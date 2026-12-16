package Categories; // Defineix el paquet al qual pertany la classe Traumatologia

public class Traumatologia extends Pacient{ // Defineix la classe Traumatologia que hereta de la classe Pacient, representant un pacient amb especialitat en traumatologia
    private String zonaLesionada;
    private int diesDesDeLesio;
    private final static double PUNTS_EXTRA = 0.0; 

    public Traumatologia(String codi, String nom, int edat, boolean alergiaMedicament, String zonaLesionada){ // Constructor de la classe Traumatologia que inicialitza els atributs amb els valors proporcionats com a paràmetres, cridant al constructor de la classe pare Pacient per inicialitzar els atributs heretats
        super(codi, nom, edat, alergiaMedicament);
        this.zonaLesionada = zonaLesionada;
        this.diesDesDeLesio = 0;
    }
     @Override // Sobreescriu el mètode abstracte calcularPuntsExtra() de la classe Pacient per retornar els punts extra específics de la especialitat Traumatologia, que en aquest cas és 0.0
    protected double calcularPuntsExtra() { // Mètode protegit que retorna els punts extra específics de la especialitat Traumatologia
        return PUNTS_EXTRA;
    }

    public String getzonaLesionada(){ // Mètode públic per obtenir la zona lesionada del pacient, retornant el valor de l'atribut zonaLesionada
        return this.zonaLesionada;
    }
    @Override // Sobreescriu el mètode abstracte copia() de la classe Pacient per crear i retornar una còpia de l'objecte Traumatologia actual, utilitzant el constructor de la classe Traumatologia amb els atributs de l'objecte actual
    public Pacient copia() { // Mètode públic que crea i retorna una còpia de l'objecte Traumatologia actual, utilitzant el constructor de la classe Traumatologia amb els atributs de l'objecte actual
        return new Traumatologia (this.getCodi(), this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getzonaLesionada());
    }

    @Override // Sobreescriu el mètode abstracte getEspecialitat() de la classe Pacient per retornar el nom de l'especialitat del pacient, que en aquest cas és "traumatologia"
    public String getEspecialitat() { // Mètode públic que retorna el nom de l'especialitat del pacient, que en aquest cas és "traumatologia"
        return "traumatologia";
    }

    public int getDiesDesDeLesio() { // Mètode públic per obtenir el nombre de dies des de la lesió del pacient, retornant el valor de l'atribut diesDesDeLesio
        return diesDesDeLesio;
    }

    @Override // Sobreescriu el mètode toString() de la classe Pacient per retornar una representació en forma de cadena de text de l'objecte Traumatologia, incloent informació sobre el codi, nom, edat, especialitat, al·lèrgies, estat d'urgència, dies des de la lesió i zona lesionada
    public String toString() { // Sobreescriu el mètode toString() de la classe Pacient per retornar una representació en forma de cadena de text de l'objecte Traumatologia, incloent informació sobre el codi, nom, edat, especialitat, al·lèrgies, estat d'urgència, dies des de la lesió i zona lesionada
        return super.toString() + " | Dies des de la lesió: " + diesDesDeLesio + " | Zona lesió: " + zonaLesionada;
    }
}
