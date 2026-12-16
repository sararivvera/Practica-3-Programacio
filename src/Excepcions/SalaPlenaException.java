package Excepcions; //Importa les classes necessàries per a les excepcions 

public class SalaPlenaException extends Exception { //Defineix la classe de excepcions propies i no de java

    public SalaPlenaException(String nom) { //Un mètode que envia un missatge cada cop que la sala estigui plena 
        super("No es pot afegir " + nom + " perquè la sala d'espera ja està plena ");
    }
}