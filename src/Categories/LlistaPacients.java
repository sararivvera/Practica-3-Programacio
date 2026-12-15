package Categories;

import java.io.Serializable;
import Excepcions.*;

public class LlistaPacients implements Serializable {
    private int numPacients;
    private Pacient[] llista;
    private static final int CAPACITAT = 30;

    public LlistaPacients(int mida){
        if (mida <= 0) {
            mida = CAPACITAT;
        } else if (mida > CAPACITAT) {
            mida = CAPACITAT;
        }
        try {
            llista = new Pacient[mida];
        } catch (OutOfMemoryError e) {
            System.out.println("No s'ha pogut crear la llista de pacients: " + e.getMessage());
            llista = new Pacient[CAPACITAT];
        } catch (IllegalArgumentException e) {
            System.out.println("La mida ha de ser positiva: " + e.getMessage());
            llista = new Pacient[CAPACITAT];
        } 
        llista = new Pacient[mida];
        numPacients = 0;
    }

    //Afegir un nou pacient que arriba a la sala d’espera d’urgències recollint les totes les dades perteclat. Si la sala és plena, la llista activarà una excepció i l’aplicació mostrarà un missatge.


    public void afegirPacient (Pacient nouPacient) throws SalaPlenaException {
        if (nouPacient == null) {
            try {
                throw new IllegalArgumentException("No es pot afegir un pacient nul.");
            } catch (IllegalArgumentException e) {
                System.out.println("No es pot afegir un pacient nul.");
            } catch (Exception e) {
                System.out.println("S'ha produït un error inesperat: " + e.getMessage());
            } 
        } 
        if (numPacients >= llista.length) {
            try {
                throw new IllegalStateException("No es pot afegir més pacients, la llista està plena.");
            } catch (IllegalStateException e) {
                System.out.println("No es pot afegir més pacients, la llista està plena.");
            } catch (Exception e) {
                System.out.println("S'ha produït un error inesperat: " + e.getMessage());
            } 
        }
        if(numPacients < llista.length){
            llista[numPacients] = nouPacient.copia();
            numPacients++;
        }
    }

//m'he equivocat i es per persona
/**public void incrementarUrgenciaPacient(String codi, double punts) {
    if (codi == null) {
        try {
            throw new IllegalArgumentException("El codi del pacient no pot ser nul o buit.");
        } catch (IllegalArgumentException e) {
            System.out.println("El codi del pacient no pot ser nul o buit.");
        } catch (Exception e) {
            System.out.println("S'ha produït un error inesperat: " + e.getMessage());
        }
    } else {
        boolean pacientTrobat = false;
        for (int i = 0; i < numPacients; i++) { 
             if (pacientTrobat) {
            try {
                throw new IllegalArgumentException("No s'ha trobat cap pacient amb el codi proporcionat.");
            } catch (IllegalArgumentException e) {
                System.out.println("No s'ha trobat cap pacient amb el codi proporcionat.");
            } catch (Exception e) {
                System.out.println("S'ha produït un error inesperat: " + e.getMessage());
            } 
        }
        else {
                llista[i].incrementarUrgencia(punts);
                pacientTrobat = true;
                    }
                }
       
            }
        }
    /**/
//incrementar urgencia a tots els pacients de la llista


    public boolean assignarGrauUrgencia(String codi) {
        boolean pacientTrobat = false;
        if (codi == null) {
            pacientTrobat = false;
        }
        for (int i = 0; i < numPacients; i++) {
            if (llista[i].getCodi().equals(codi)) {
                llista[i].assignarUrgenciaCribratge();
                pacientTrobat = true;
            }
            pacientTrobat = false;
        }
        return pacientTrobat;
    }    
    
    public void incrementarUrgenciaPacient(double punts) {
        if (punts < 0.0) {
            try {
                throw new IllegalArgumentException("Els punts d'increment no poden ser negatius.");
            } catch (IllegalArgumentException e) {
                System.out.println("Els punts d'increment no poden ser negatius.");
            } catch (Exception e) {
                System.out.println("S'ha produït un error inesperat: " + e.getMessage());
            } catch (Throwable t) {
                System.out.println("S'ha produït un error crític: " + t.getMessage());
            }
        } else {
            for (int i = 0; i < numPacients; i++) {
                llista[i].incrementarUrgencia(punts);
            }
        }
    }



//FALTA LO DE MOSTRAR PER PANTALLA I GUARDAR DADES EN UN FITXER DE TEXT
    public Pacient treurePacientMesUrgent() {
        Pacient pacientMesUrgent = null;
        if (numPacients == 0) {
            return null;
        } else {
            int posMax=0;
            for (int i = 0; i < numPacients; i++) {
                if (llista[i].getGrauUrgencia() > llista[posMax].getGrauUrgencia()) {
                    posMax = i;
                }
            }
             pacientMesUrgent = llista[posMax];
            for (int j = posMax; j < numPacients - 1; j++) {
                llista[j] = llista[j + 1];
            }
            llista[numPacients - 1] = null;
            numPacients--;
          
        return pacientMesUrgent;
    }
}

    //URGENCIA MES ALTA PER ESPECIALITAT
public double urgenciamesAlta (String especialitat) {
  double urg= 0.0;
  if (especialitat == null) {
        try {   
            throw new IllegalArgumentException("L'especialitat no pot ser nul o buit.");
        } catch (IllegalArgumentException e) {
            System.out.println("L'especialitat no pot ser nul o buit.");
        } catch (Exception e) {
            System.out.println("S'ha produït un error inesperat: " + e.getMessage());
        }
    }
  else {    
    boolean pacientTrobat = false;
    for (int i = 0; i < numPacients; i++) {
        if (llista[i].getEspecialitat().equalsIgnoreCase(especialitat)) {
            if (!pacientTrobat || llista[i].getGrauUrgencia() > urg) {
                urg = llista[i].getGrauUrgencia();
                pacientTrobat = true;
            }
        }
    }
}
return urg;
}


 public int QuantsAlergics() {
    int comptador = 0;
    for (int i = 0; i < numPacients; i++) {
        if (llista[i].getAlergiaMedicament()) {
            comptador++;
        }
    }
    return comptador;
 }

  public int donesDiabetisGestacional() {
    int comptador=0;
    for (int i = 0; i < numPacients; i++) {
        if (llista[i] instanceof Ginecologia) {
            Ginecologia ginecologia = (Ginecologia) llista[i];
            if (ginecologia.getdiabetisGestacional()) {
                comptador++;
            }
        }
    }
    return comptador;
 }

 // QUANTS PACIENTS EN CARDIOLOGIA A MES DE X MINUTS DES DEL INICI DELS SIMPTOMES
 public int quantsPacientsCardiologia(int minuts) {
    int comptador = 0;
    for (int i = 0; i < numPacients; i++) {
        if (llista[i] instanceof Cardiologia) {
            Cardiologia cardiologia = (Cardiologia) llista[i];
            if (cardiologia.getMinutsSimptomes() > minuts) {
                comptador++;
            }
        }
    }
    return comptador;
 }
 
public void mostrarPacients() {
        for (int i = 0; i < numPacients; i++) {
            System.out.println(llista[i].toString());
        }
    }

//Ara les consultes

public void mostrarPacientsPerEspecialitat(String especialitat) {
        for (int i = 0; i < numPacients; i++) {
            if (llista[i].getEspecialitat().equalsIgnoreCase(especialitat)) {
                System.out.println(llista[i].toString());
            }
        }
    }

    public int getNumPacients() {
        return numPacients;
    }

    public Pacient[] getLlistaPacients() {
        return llista;
    }
}





