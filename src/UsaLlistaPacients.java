public class UsaLlistaPacients{

     public static void main(String[] args) {

        LlistaPacients llista = new LlistaPacients(30);
        
        Pacient p1 = new Cardiologia("Denisa", 20, false, 30);
        Pacient p2 = new Traumatologia("Salma", 19, true, "Braç");
        Pacient p3 = new Ginecologia("Laura", 30, false, true, true);
        Pacient p4 = new Altres("Pere", 40, false, "Mal de cap");

        llista.afegirPacient(p1);
        llista.afegirPacient(p2);
        llista.afegirPacient(p3);
        llista.afegirPacient(p4);
}