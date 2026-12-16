package Categories;

public class Altres extends Pacient{ // Defineix la classe Altres que hereta de la classe Pacient, representant un pacient amb especialitat en altres categories
    //li fico control + . per afegir metodes inadherits
    private String explicacioPacient; // Atribut privat per emmagatzemar l'explicació del pacient sobre la seva situació o condició
    private final static double PUNTS_EXPLICACIO = 0.0; // Constant que defineix els punts extra associats a l'explicació del pacient, que en aquest cas és 0.0

    public Altres(String codi, String nom, int edat, boolean alergiaMedicament, String explicacioPacient){ // Constructor de la classe Altres que inicialitza els atributs amb els valors proporcionats com a paràmetres, cridant al constructor de la classe pare Pacient per inicialitzar els atributs heretats
        super(codi, nom, edat, alergiaMedicament); // Crida al constructor de la classe pare Pacient per inicialitzar els atributs heretats
        this.explicacioPacient = explicacioPacient; // Inicialitza l'atribut explicacioPacient amb el valor proporcionat com a paràmetre
    }
    
    public String getexplicacioPacient(){ // Mètode públic per obtenir l'explicació del pacient, retornant el valor de l'atribut explicacioPacient
        return this.explicacioPacient; // Retorna el valor de l'atribut explicacioPacient, que conté l'explicació del pacient sobre la seva situació o condició
    }


    @Override // Sobreescriu el mètode abstracte copia() de la classe Pacient per crear i retornar una còpia de l'objecte Altres actual, utilitzant el constructor de la classe Altres amb els atributs de l'objecte actual
    public Pacient copia() { // Mètode públic que crea i retorna una còpia de l'objecte Altres actual, utilitzant el constructor de la classe Altres amb els atributs de l'objecte actual
        return new Altres (this.getCodi(), this.getNom(), this.getEdat(), this.getAlergiaMedicament(), this.getexplicacioPacient());
    }

    @Override // Sobreescriu el mètode abstracte calcularPuntsExtra() de la classe Pacient per retornar els punts extra específics de la especialitat Altres, que en aquest cas és 0.0
    protected double calcularPuntsExtra() { // Mètode protegit que retorna els punts extra específics de la especialitat Altres
       return PUNTS_EXPLICACIO;
    }

    @Override // Sobreescriu el mètode abstracte getEspecialitat() de la classe Pacient per retornar el nom de l'especialitat del pacient, que en aquest cas és "Altres"
    public String getEspecialitat() { // Mètode públic que retorna el nom de l'especialitat del pacient, que en aquest cas és "Altres"
        return "Altres";
    }

    @Override // Sobreescriu el mètode toString() de la classe Pacient per retornar una representació en forma de cadena de text de l'objecte Altres, incloent informació sobre el codi, nom, edat, especialitat, al·lèrgies, estat d'urgència i explicació del pacient
    public String toString() { // Sobreescriu el mètode toString() de la classe Pacient per retornar una representació en forma de cadena de text de l'objecte Altres, incloent informació sobre el codi, nom, edat, especialitat, al·lèrgies, estat d'urgència i explicació del pacient
        return super.toString() + " | Altres: " + explicacioPacient;
    }
}
