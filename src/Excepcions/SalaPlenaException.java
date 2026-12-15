package Excepcions;

public class SalaPlenaException extends Exception {

    public SalaPlenaException(String nom) {
        super("No es pot afegir " + nom + " perquè la sala d'espera ja està plena ");
    }
}