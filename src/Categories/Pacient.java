package Categories; // Defineix el paquet al qual pertany la classe Pacient
import java.io.Serializable; // Importa la interfície Serializable per permetre la serialització de la classe Pacient

public abstract class Pacient implements Serializable { // Defineix la classe abstracta Pacient que implementa la interfície Serializable per permetre la serialització dels objectes de la classe

    private String codi; //Definim atributs privats de la classe Pacient per emmagatzemar informació sobre el pacient
    private String nom;
    private int edat;
    private boolean alergiaMedicament;
    private double grauUrgencia;
    private boolean urgenciaAssignada;
    private final static double MAX_GRAU_URGENCIA = 5.0; //Definim constants per establir els valors màxims i mínims del grau d'urgència
    private final static double MIN_GRAU_URGENCIA = 0.0;

    public Pacient(String codi, String nom, int edat, boolean alergiaMedicament) { // Constructor de la classe Pacient que inicialitza els atributs amb els valors proporcionats com a paràmetres
        this.codi = codi;
        this.nom = nom;
        this.edat = edat;
        this.alergiaMedicament = alergiaMedicament;
        this.grauUrgencia = 0.0;
        this.urgenciaAssignada = false;
    }

    //CALCUL URGENCIA 

    private double normalitzarGrau(double grau) { // Mètode privat per normalitzar el grau d'urgència dins dels límits establerts, retornant el valor normalitzat
        double urg;
        if (grau < MIN_GRAU_URGENCIA) { // Comprova si el grau és inferior al mínim establert i assigna el valor mínim si és així
            urg = MIN_GRAU_URGENCIA;
        } else if (grau > MAX_GRAU_URGENCIA) { // Comprova si el grau és superior al màxim establert i assigna el valor màxim si és així
            urg = MAX_GRAU_URGENCIA;
        } else {
            urg = grau; // Assigna el valor del grau si està dins dels límits establerts
        }
        return urg; 
    }

    public void assignarUrgenciaCribratge() { // Mètode públic per assignar el grau d'urgència al pacient després del cribratge, calculant el grau basat en l'edat i els punts extra, i normalitzant-lo dins dels límits establerts
        double grau = (this.edat / 20.0) + calcularPuntsExtra(); // Calcula el grau d'urgència basat en l'edat i els punts extra obtinguts del mètode abstracte calcularPuntsExtra()
        this.grauUrgencia = normalitzarGrau(grau); // Normalitza el grau d'urgència calculat dins dels límits establerts
        this.urgenciaAssignada = true;
    }

    public void incrementarUrgencia(double punts) { // Mètode públic per incrementar el grau d'urgència del pacient amb un valor de punts proporcionat com a paràmetre, normalitzant-lo dins dels límits establerts
        if (punts < 0.0) { // Comprova si els punts proporcionats són negatius i llença una excepció si és així
       try{  // Llença una excepció IllegalArgumentException amb un missatge d'error si els punts són negatius
        throw new  IllegalArgumentException("Els punts d'increment no poden ser negatius."); // Llença una excepció IllegalArgumentException amb un missatge d'error si els punts són negatius
        } catch (IllegalArgumentException e) { // Captura l'excepció IllegalArgumentException i mostra un missatge d'error per pantalla
            System.out.println(e.getMessage());
        } catch (Exception e) { // Captura qualsevol altra excepció i mostra un missatge d'error per pantalla
            System.out.println("S'ha produït un error inesperat: " + e.getMessage());
        } catch (Throwable t) { // Captura qualsevol error crític i mostra un missatge d'error per pantalla
            System.out.println("S'ha produït un error crític: " + t.getMessage());
        }
        }
        this.grauUrgencia = normalitzarGrau(this.grauUrgencia + punts); // Normalitza el grau d'urgència incrementat dins dels límits establerts
        this.urgenciaAssignada = true; // Marca el pacient com a urgència assignada després d'incrementar el grau d'urgència
    }


    protected abstract double calcularPuntsExtra(); // Mètode abstracte protegit que ha de ser implementat per les subclasses per calcular els punts extra específics de cada especialitat, retornant el valor dels punts extra

   
    public abstract String getEspecialitat(); // Mètode abstracte públic que ha de ser implementat per les subclasses per obtenir l'especialitat del pacient, retornant el nom de l'especialitat com a cadena de text

    public String getCodi() { // Mètode públic per obtenir el codi del pacient, retornant el valor de l'atribut codi
        return codi;
    }

    public String getNom() { // Mètode públic per obtenir el nom del pacient, retornant el valor de l'atribut nom
        return nom;
    }

    public int getEdat() { // Mètode públic per obtenir l'edat del pacient, retornant el valor de l'atribut edat
        return edat;
    }

    public boolean getAlergiaMedicament() { // Mètode públic per obtenir la informació sobre si el pacient té al·lèrgies a medicaments, retornant el valor de l'atribut alergiaMedicament
        return alergiaMedicament;
    }

    public double getGrauUrgencia() { // Mètode públic per obtenir el grau d'urgència del pacient, retornant el valor de l'atribut grauUrgencia
        return grauUrgencia;
    }

    public boolean isUrgenciaAssignada() { // Mètode públic per comprovar si el pacient té urgència assignada, retornant el valor de l'atribut urgenciaAssignada
        return urgenciaAssignada;
    }

    @Override
    public String toString() { // Mètode públic que retorna una representació en forma de cadena de text de l'objecte Pacient, incloent informació sobre el codi, nom, edat, especialitat, al·lèrgies i estat d'urgència
        String estatUrgencia = urgenciaAssignada
                ? String.format("%.2f", grauUrgencia)
                : "Pendent de cribratge";
        return "[" + codi + "] " + nom + " | Edat: " + edat
                + " | Especialitat: " + getEspecialitat()
                + " | Al·lèrgia: " + (alergiaMedicament ? "Si" : "No")
                + " | Urgència: " + estatUrgencia;
    }

   public abstract Pacient copia(); // Mètode abstracte públic que ha de ser implementat per les subclasses per crear una còpia de l'objecte Pacient, retornant un nou objecte Pacient amb els mateixos atributs
   
}

