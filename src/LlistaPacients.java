import Categories.Pacient;

public class LlistaPacients{
    private int numPacients;
    private Pacient[] llista;

    public LlistaPacients(int mida){
        llista = new Pacient[mida];
        numPacients = 0;
    }

    public void afegirPacient (Pacient nouPacient){
        if(numPacients < llista.length){
            llista[numPacients] = nouPacient.copia();
            numPacients++;
        }
    }
}
