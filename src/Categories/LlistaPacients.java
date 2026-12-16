package Categories; // Defineix el paquet Categories on es troba la classe LlistaPacients

import java.io.Serializable; // Importa la interfície Serializable per permetre la serialització de l'objecte LlistaPacients
import Excepcions.*; // Importa les classes d'excepcions personalitzades del paquet Excepcions

public class LlistaPacients implements Serializable { // Defineix la classe LlistaPacients que implementa Serializable per permetre la serialització de l'objecte
    private int numPacients; // Defineix una variable per emmagatzemar el nombre de pacients actuals a la llista
    private Pacient[] llista; // Defineix un array de Pacient per emmagatzemar els pacients de la llista
    private static final int CAPACITAT = 30; // Defineix la capacitat màxima de la llista de pacients com a constant

    public LlistaPacients(int mida){ // Constructor de la classe LlistaPacients que rep com a paràmetre la mida inicial de la llista
        if (mida <= 0) {
            mida = CAPACITAT;
        } else if (mida > CAPACITAT) {
            mida = CAPACITAT;
        }
        try { // Intenta crear l'array de pacients amb la mida especificada, capturant possibles excepcions
            llista = new Pacient[mida];
        } catch (OutOfMemoryError e) { // Captura l'excepció OutOfMemoryError si no hi ha prou memòria per crear l'array i mostra un missatge d'error
            System.out.println("No s'ha pogut crear la llista de pacients: " + e.getMessage());
            llista = new Pacient[CAPACITAT]; // Assigna la capacitat màxima com a mida de l'array si hi ha un error de memòria
        } catch (IllegalArgumentException e) { // Captura l'excepció IllegalArgumentException si la mida és negativa i mostra un missatge d'error
            System.out.println("La mida ha de ser positiva: " + e.getMessage());
            llista = new Pacient[CAPACITAT]; // Assigna la capacitat màxima com a mida de l'array si hi ha un error d'argument il·legal
        } 
        llista = new Pacient[mida];
        numPacients = 0;
    }

    //Afegir un nou pacient que arriba a la sala d’espera d’urgències recollint les totes les dades perteclat. Si la sala és plena, la llista activarà una excepció i l’aplicació mostrarà un missatge.


    public void afegirPacient (Pacient nouPacient) throws SalaPlenaException { // Mètode per afegir un nou pacient a la llista de pacients, llençant una excepció si la sala està plena
        if (nouPacient == null) { // Comprova si el pacient a afegir és nul i llença una excepció si és així
            try { // Intenta llençar una excepció IllegalArgumentException si el pacient és nul, capturant possibles excepcions
                throw new IllegalArgumentException("No es pot afegir un pacient nul."); // Llença una excepció si el pacient és nul
            } catch (IllegalArgumentException e) {// Captura l'excepció IllegalArgumentException i mostra un missatge d'error
                System.out.println("No es pot afegir un pacient nul."); 
            } catch (Exception e) { // Captura qualsevol altra excepció i mostra un missatge d'error
                System.out.println("S'ha produït un error inesperat: " + e.getMessage());
            } 
        } 
        if (numPacients >= llista.length) { // Comprova si la llista està plena i llença una excepció si és així
            try {
                throw new IllegalStateException("No es pot afegir més pacients, la llista està plena."); // Llença una excepció si la llista està plena
            } catch (IllegalStateException e) { // Captura l'excepció IllegalStateException i mostra un missatge d'error
                System.out.println("No es pot afegir més pacients, la llista està plena.");
            } catch (Exception e) { // Captura qualsevol altra excepció i mostra un missatge d'error
                System.out.println("S'ha produït un error inesperat: " + e.getMessage());
            } 
        }
        if(numPacients < llista.length){ // Comprova si hi ha espai a la llista abans d'afegir el nou pacient
            llista[numPacients] = nouPacient.copia(); //    Afegir una còpia del pacient a la llista per evitar modificacions externes
            numPacients++; // Incrementa el nombre de pacients actuals a la llista
        }
    }

//incrementar urgencia a tots els pacients de la llista


    public boolean assignarGrauUrgencia(String codi) { // Mètode per assignar el grau d'urgència a un pacient de la llista segons el seu codi, retornant true si s'ha trobat i assignat correctament
        boolean pacientTrobat = false; // Inicialitza la variable pacientTrobat a false per indicar que encara no s'ha trobat el pacient amb el codi especificat    
        if (codi == null) { // Comprova si el codi és nul i llença una excepció si és així
            pacientTrobat = false;
        }
        for (int i = 0; i < numPacients; i++) { // Itera sobre tots els pacients de la llista per buscar el pacient amb el codi especificat
            if (llista[i].getCodi().equals(codi)) { // Comprova si el codi del pacient actual coincideix amb el codi especificat
                llista[i].assignarUrgenciaCribratge(); // Assigna el grau d'urgència al pacient actual mitjançant el mètode assignarUrgenciaCribratge
                pacientTrobat = true; // Actualitza la variable pacientTrobat a true per indicar que s'ha trobat i assignat el grau d'urgència al pacient
            }
            pacientTrobat = false; // Si el codi no coincideix, manté pacientTrobat a false per indicar que encara no s'ha trobat el pacient amb el codi especificat
        }
        return pacientTrobat;
    }    
    
    public void incrementarUrgenciaPacient(double punts) { // Mètode per incrementar l'urgència de tots els pacients de la llista amb els punts especificats, llençant una excepció si els punts són negatius
        if (punts < 0.0) { // Comprova si els punts a incrementar són negatius i llença una excepció si és així
            try { // Intenta llençar una excepció IllegalArgumentException si els punts són negatius, capturant possibles excepcions
                throw new IllegalArgumentException("Els punts d'increment no poden ser negatius."); // Llença una excepció si els punts són negatius
            } catch (IllegalArgumentException e) { // Captura l'excepció IllegalArgumentException i mostra un missatge d'error
                System.out.println("Els punts d'increment no poden ser negatius.");
            } catch (Exception e) { // Captura qualsevol altra excepció i mostra un missatge d'error
                System.out.println("S'ha produït un error inesperat: " + e.getMessage());
            } catch (Throwable t) { // Captura qualsevol error crític i mostra un missatge d'error
                System.out.println("S'ha produït un error crític: " + t.getMessage());
            }
        } else { // Si els punts són vàlids, incrementa l'urgència de tots els pacients de la llista amb els punts especificats
            for (int i = 0; i < numPacients; i++) {
                llista[i].incrementarUrgencia(punts); // Crida al mètode incrementarUrgencia del pacient actual per incrementar el seu grau d'urgència amb els punts especificats
            }
        }
    }



//FALTA LO DE MOSTRAR PER PANTALLA I GUARDAR DADES EN UN FITXER DE TEXT
    public Pacient treurePacientMesUrgent() { // Mètode per treure el pacient amb el grau d'urgència més alt de la llista, retornant-lo i eliminant-lo de la llista
        Pacient pacientMesUrgent = null; // Inicialitza la variable pacientMesUrgent a null per emmagatzemar el pacient amb el grau d'urgència més alt
        if (numPacients == 0) { // Comprova si la llista està buida i retorna null si és així
            return null;
        } else {
            int posMax=0; // Inicialitza la variable posMax a 0 per emmagatzemar la posició del pacient amb el grau d'urgència més alt
            for (int i = 0; i < numPacients; i++) {
                if (llista[i].getGrauUrgencia() > llista[posMax].getGrauUrgencia()) { // Comprova si el grau d'urgència del pacient actual és més alt que el del pacient amb el grau d'urgència més alt fins ara
                    posMax = i; // Actualitza la variable posMax amb la posició del pacient amb el grau d'urgència més alt fins ara
                }
            }
             pacientMesUrgent = llista[posMax]; // Assigna el pacient amb el grau d'urgència més alt a la variable pacientMesUrgent
            for (int j = posMax; j < numPacients - 1; j++) { // Desplaça tots els pacients posteriors al pacient amb el grau d'urgència més alt una posició cap enrere per eliminar-lo de la llista
                llista[j] = llista[j + 1]; // Assigna el pacient següent a la posició actual per desplaçar-los cap enrere
            }
            llista[numPacients - 1] = null; // Assigna null a l'última posició de la llista per eliminar el pacient amb el grau d'urgència més alt
            numPacients--; // Decrementa el nombre de pacients actuals a la llista
          
        return pacientMesUrgent;
    }
}

    //URGENCIA MES ALTA PER ESPECIALITAT
public double urgenciamesAlta (String especialitat) { // Mètode per obtenir el grau d'urgència més alt entre els pacients de la llista que pertanyen a una especialitat específica, retornant el grau d'urgència més alt o 0.0 si no hi ha pacients amb aquesta especialitat
  double urg= 0.0; // Inicialitza la variable urg a 0.0 per emmagatzemar el grau d'urgència més alt entre els pacients de l'especialitat especificada
  if (especialitat == null) { // Comprova si l'especialitat és nul i llença una excepció si és així
        try { // Intenta llençar una excepció IllegalArgumentException si l'especialitat és nul, capturant possibles excepcions
            throw new IllegalArgumentException("L'especialitat no pot ser nul o buit.");
        } catch (IllegalArgumentException e) { // Captura l'excepció IllegalArgumentException i mostra un missatge d'error
            System.out.println("L'especialitat no pot ser nul o buit.");
        } catch (Exception e) { // Captura qualsevol altra excepció i mostra un missatge d'error
            System.out.println("S'ha produït un error inesperat: " + e.getMessage());
        }
    }
  else {    // Si l'especialitat és vàlida, busca el grau d'urgència més alt entre els pacients de la llista que pertanyen a aquesta especialitat
    boolean pacientTrobat = false; // Inicialitza la variable pacientTrobat a false per indicar que encara no s'ha trobat cap pacient amb l'especialitat especificada
    for (int i = 0; i < numPacients; i++) {
        if (llista[i].getEspecialitat().equalsIgnoreCase(especialitat)) { // Comprova si l'especialitat del pacient actual coincideix amb l'especialitat especificada, ignorant majúscules i minúscules
            if (!pacientTrobat || llista[i].getGrauUrgencia() > urg) { // Comprova si encara no s'ha trobat cap pacient amb l'especialitat especificada o si el grau d'urgència del pacient actual és més alt que el grau d'urgència més alt fins ara
                urg = llista[i].getGrauUrgencia(); // Actualitza la variable urg amb el grau d'urgència del pacient actual si és més alt que el grau d'urgència més alt fins ara
                pacientTrobat = true;
            }
        }
    }
}
return urg;
}


 public int QuantsAlergics() { // Mètode per comptar el nombre de pacients amb al·lèrgies a medicaments a la llista, retornant el nombre de pacients amb al·lèrgies
    int comptador = 0;  // Inicialitza la variable comptador a 0 per emmagatzemar el nombre de pacients amb al·lèrgies a medicaments
    for (int i = 0; i < numPacients; i++) {
        if (llista[i].getAlergiaMedicament()) { // Comprova si el pacient actual té al·lèrgies a medicaments i incrementa el comptador si és així
            comptador++; 
        }
    }
    return comptador;
 }

  public int donesDiabetisGestacional() { // Mètode per comptar el nombre de dones amb diabetis gestacional a la llista, retornant el nombre de dones amb diabetis gestacional
    int comptador=0;
    for (int i = 0; i < numPacients; i++) {
        if (llista[i] instanceof Ginecologia) { // Comprova si el pacient actual és una instància de la classe Ginecologia i incrementa el comptador si és així
            Ginecologia ginecologia = (Ginecologia) llista[i]; // Converteix el pacient actual a una instància de Ginecologia per accedir als mètodes específics de la classe Ginecologia
            if (ginecologia.getdiabetisGestacional()) { // Comprova si la dona actual té diabetis gestacional i incrementa el comptador si és així
                comptador++;
            }
        }
    }
    return comptador;
 }

 // QUANTS PACIENTS EN CARDIOLOGIA A MES DE X MINUTS DES DEL INICI DELS SIMPTOMES
 public int quantsPacientsCardiologia(int minuts) { // Mètode per comptar el nombre de pacients de la llista que són instàncies de la classe Cardiologia i que tenen més de X minuts des del començament dels símptomes, retornant el nombre de pacients que compleixen aquesta condició
    int comptador = 0; // Inicialitza la variable comptador a 0 per emmagatzemar el nombre de pacients que compleixen la condició especificada
    for (int i = 0; i < numPacients; i++) { 
        if (llista[i] instanceof Cardiologia) { // Comprova si el pacient actual és una instància de la classe Cardiologia
            Cardiologia cardiologia = (Cardiologia) llista[i]; // Converteix el pacient actual a una instància de Cardiologia per accedir als mètodes específics de la classe Cardiologia
            if (cardiologia.getMinutsSimptomes() > minuts) { // Comprova si el pacient actual té més de X minuts des del començament dels símptomes i incrementa el comptador si és així
                comptador++;
            }
        }
    }
    return comptador;
 }
 
public void mostrarPacients() { // Mètode per mostrar tots els pacients de la llista per pantalla, cridant el mètode toString() de cada pacient
        for (int i = 0; i < numPacients; i++) {
            System.out.println(llista[i].toString()); // Crida al mètode toString() de cada pacient per mostrar les seves dades per pantalla
        }
    }

//Ara les consultes

public void mostrarPacientsPerEspecialitat(String especialitat) { // Mètode per mostrar tots els pacients de la llista que pertanyen a una especialitat específica per pantalla, cridant el mètode toString() de cada pacient que compleixi la condició
        for (int i = 0; i < numPacients; i++) { 
            if (llista[i].getEspecialitat().equalsIgnoreCase(especialitat)) { // Comprova si l'especialitat del pacient actual coincideix amb l'especialitat especificada, ignorant majúscules i minúscules
                System.out.println(llista[i].toString()); // Crida al mètode toString() del pacient actual per mostrar les seves dades per pantalla si compleix la condició
            }
        }
    }

    public int getNumPacients() { // Mètode per obtenir el nombre de pacients actuals a la llista, retornant el valor de la variable numPacients
        return numPacients;
    }

    public Pacient[] getLlistaPacients() { // Mètode per obtenir l'array de pacients de la llista, retornant el valor de la variable llista
        return llista;
    }
}





