import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;
import Categories.*;
import Excepcions.*;
public class UsaLlistaPacients { 

    private static final String FITXER = "pacients_tractament.txt"; // Fitxer de text on es guardaran els pacients atesos
    private static final String FITXER_LLISTA = "llista_pacients.dat"; // Fitxer binari on es desarà la llista de pacients
    private static final int CAPACITAT_INICIAL = 30; // Capacitat inicial de la llista de pacients

    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); // Scanner per llegir les entrades de l'usuari
        LlistaPacients sala = carregarLlista(FITXER_LLISTA); // Carrega la llista de pacients des del fitxer binari, si existeix

        if (sala == null) { // Si no existeix cap llista prèvia, crea una nova amb la capacitat inicial
            sala = new LlistaPacients(CAPACITAT_INICIAL); // Crea una nova llista de pacients amb la capacitat inicial
            System.out.println("S'ha creat una nova llista de pacients amb capacitat "+ CAPACITAT_INICIAL + ".");
        }

        int opcio = -1; // Variable per emmagatzemar l'opció seleccionada pel menú
        while (opcio != 0) { // Bucle principal del programa fins que l'usuari decideixi sortir (opció 0)
            mostrarMenu();  // Mostra el menú d'opcions a l'usuari
            System.out.print("Escull una opció: ");
            try { // Intentem llegir l'opció seleccionada per l'usuari
                opcio = Integer.parseInt(scanner.nextLine()); // Llegeix l'opció seleccionada per l'usuari i la converteix a enter
            } catch (NumberFormatException e) { // Si l'entrada no és un número vàlid, mostra un missatge d'error
                System.out.println("Introdueix un número vàlid."); // Mostra un missatge d'error si l'entrada no és un número vàlid
            }

            switch (opcio) { // Comença un bloc switch per gestionar les diferents opcions del menú
                case 1:
                    afegirPacientMenu(sala, scanner); // Crida al mètode per afegir un pacient a la llista
                    break;
                case 2:
                    ferCribratgeMenu(sala, scanner); // Crida al mètode per fer el cribratge d'un pacient segons el seu codi
                    break;
                case 3:
                    incrementarUrgenciaMenu(sala, scanner); // Crida al mètode per incrementar l'urgència de tots els pacients de la llista
                    break;
                case 4:
                    atendrePacientMesUrgent(sala, FITXER); // Crida al mètode per treure el pacient més urgent i guardar-lo al fitxer de text
                    break;
                case 5:
                    estadistiquesMenu(sala, scanner); // Crida al mètode per mostrar estadístiques sobre els pacients de la llista
                    break;
                case 6:
                    guardarLlista(sala, FITXER_LLISTA); // Crida al mètode per desar la llista de pacients al fitxer binari
                    break;
                case 0:
                    guardarLlista(sala, FITXER_LLISTA); // Desa la llista de pacients abans de sortir del programa
                    System.out.println("Sortint del programa...");
                    break;
                default: // Si l'opció seleccionada no és vàlida, mostra un missatge d'error
                    System.out.println("Opció no vàlida."); 
                    break;
            }
        }

        scanner.close(); // Tanca el scanner per alliberar recursos
    }

    private static void mostrarMenu() { // Mètode per mostrar el menú d'opcions a l'usuari
        System.out.println("\n--- MENÚ HOSPITAL ---");
        System.out.println("1. Afegir pacient");
        System.out.println("2. Fer cribratge per codi");
        System.out.println("3. Incrementar urgència a tots");
        System.out.println("4. Treure pacient més urgent i guardar al .txt");
        System.out.println("5. Estadístiques");
        System.out.println("6. Desar llista ara");
        System.out.println("0. Desar i sortir");
    }

    private static void afegirPacientMenu(LlistaPacients sala, Scanner scanner) { // Mètode per afegir un pacient a la llista, demanant les dades a l'usuari
        System.out.println("\n--- Afegir pacient ---");
        try {
            System.out.print("Categoria (Ginecologia, Cardiologia, Traumatologia, Altres): ");
            String categoria = scanner.nextLine();

            System.out.print("Codi: ");
            String codi = scanner.nextLine(); // Llegeix el codi del pacient

            System.out.print("Nom: ");
            String nom = scanner.nextLine(); // Llegeix el nom del pacient

            System.out.print("Edat: ");
            int edat = Integer.parseInt(scanner.nextLine()); // Llegeix l'edat del pacient i la converteix a enter

            System.out.print("Al·lèrgia a medicaments (true/false): ");
            boolean alergia = Boolean.parseBoolean(scanner.nextLine()); // Llegeix si el pacient té al·lèrgia a medicaments i la converteix a boolean

            Pacient p = null; // Inicialitza la variable Pacient a null, que es crearà segons la categoria seleccionada
            if (categoria.equalsIgnoreCase("Ginecologia")) {
                System.out.print("Primer fill (true/false): ");
                boolean primerFill = Boolean.parseBoolean(scanner.nextLine()); // Llegeix si és el primer fill i la converteix a boolean
                System.out.print("Diabetis gestacional (true/false): ");
                boolean diabetis = Boolean.parseBoolean(scanner.nextLine()); // Llegeix si té diabetis gestacional i la converteix a boolean
                p = new Ginecologia(codi, nom, edat, alergia, primerFill, diabetis);
            } else if (categoria.equalsIgnoreCase("Cardiologia")) {
                System.out.print("Minuts des dels símptomes: ");
                int minuts = Integer.parseInt(scanner.nextLine()); // Llegeix els minuts des dels símptomes i la converteix a enter
                p = new Cardiologia(codi, nom, edat, alergia, minuts);
            } else if (categoria.equalsIgnoreCase("Traumatologia")) {
                System.out.print("Tipus de lesió: ");
                String lesio = scanner.nextLine(); // Llegeix el tipus de lesió del pacient
                p = new Traumatologia(codi, nom, edat, alergia, lesio);
            } else if (categoria.equalsIgnoreCase("Altres")) {
                System.out.print("Motiu de consulta: ");
                String motiu = scanner.nextLine(); // Llegeix el motiu de consulta del pacient
                p = new Altres(codi, nom, edat, alergia, motiu);
            } else {
                System.out.println("Categoria no reconeguda."); // Mostra un missatge d'error si la categoria no és reconeguda
                return;
            }

           sala.afegirPacient(p); // Afegeix el pacient a la llista, pot llençar una excepció si la sala està plena
            System.out.println("Pacient afegit.");
        } catch (SalaPlenaException e) { // Captura l'excepció si la sala està plena i mostra un missatge d'error
            System.out.println("Error: Sala plena.");
        } catch (NumberFormatException e) { // Captura l'excepció si hi ha un error en el format de les dades introduïdes i mostra un missatge d'error
            System.out.println("Error en el format de les dades introduïdes.");
        } catch (IllegalArgumentException e) { // Captura l'excepció si hi ha un argument invàlid i mostra un missatge d'error
            System.out.println("Error: Dades no vàlides.");
        }
    }

    private static void ferCribratgeMenu(LlistaPacients sala, Scanner scanner) { // Mètode per fer el cribratge d'un pacient segons el seu codi, demanant el codi a l'usuari

        System.out.print("Codi del pacient: "); // Demana a l'usuari que introdueixi el codi del pacient
        String codi = scanner.nextLine(); // Llegeix el codi del pacient introduït per l'usuari
        if (sala.assignarGrauUrgencia(codi)) { // Crida al mètode assignarGrauUrgencia de la llista de pacients, que retorna true si el pacient s'ha trobat i s'ha assignat l'urgència
            System.out.println("Cribratge assignat.");
        } else { // Si el pacient no s'ha trobat, mostra un missatge indicant-ho
            System.out.println("No s'ha trobat el pacient.");
        }
    }

    private static void incrementarUrgenciaMenu(LlistaPacients sala, Scanner scanner) { // Mètode per incrementar l'urgència de tots els pacients de la llista, demanant els punts a incrementar a l'usuari
        try {
            System.out.print("Punts a incrementar: "); // Demana a l'usuari que introdueixi els punts a incrementar
            double punts = Double.parseDouble(scanner.nextLine()); // Llegeix els punts a incrementar introduïts per l'usuari i els converteix a double
            sala.incrementarUrgenciaPacient(punts); // Crida al mètode incrementarUrgenciaPacient de la llista de pacients, que incrementa l'urgència de tots els pacients amb els punts introduïts
            System.out.println("Urgència incrementada a tots."); // Mostra un missatge indicant que l'urgència s'ha incrementat a tots els pacients
        } catch (IllegalArgumentException e) { // Captura l'excepció si els punts introduïts són negatius i mostra un missatge d'error
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void estadistiquesMenu(LlistaPacients sala, Scanner scanner) { // Mètode per mostrar estadístiques sobre els pacients de la llista, demanant a l'usuari que introdueixi l'especialitat per consultar l'urgència més alta
        System.out.print("Especialitat per consultar urgència més alta: "); // Demana a l'usuari que introdueixi l'especialitat per consultar l'urgència més alta
        String esp = scanner.nextLine(); // Llegeix l'especialitat introduïda per l'usuari
        System.out.println("Urgència més alta: " + sala.urgenciamesAlta(esp)); // Mostra l'urgència més alta per a l'especialitat introduïda
        System.out.println("Dones amb diabetis gestacional: " + sala.donesDiabetisGestacional()); // Mostra el nombre de dones amb diabetis gestacional
        System.out.println("Pacients amb al·lèrgies: " + sala.QuantsAlergics()); // Mostra el nombre de pacients amb al·lèrgies
    }
    

    /**
     * Treu el pacient més urgent, el mostra per pantalla i l'afegeix al fitxer de text.
     */
    public static void atendrePacientMesUrgent(LlistaPacients sala, String rutaTxt) { // Mètode per treure el pacient més urgent de la llista, mostrar-lo per pantalla i afegir-lo al fitxer de text
        Pacient mesUrgent = sala.treurePacientMesUrgent(); //   Treu el pacient més urgent de la llista i l'emmagatzema a la variable mesUrgent

        if (mesUrgent == null) {  // Si no hi ha pacients a la llista, mostra un missatge indicant-ho
            System.out.println("No hi ha pacients a la sala d'espera.");
        } else { // Si hi ha un pacient més urgent, el mostra per pantalla i l'afegeix al fitxer de text
            System.out.println("Pacient que entra a tractament:");
            System.out.println(mesUrgent); 

            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(rutaTxt, true)))) { // Afegeix el pacient més urgent al fitxer de text, creant-lo si no existeix i afegint al final si ja existeix
                pw.println(mesUrgent.toString()); // Afegeix la representació en cadena del pacient més urgent al fitxer de text
                System.out.println("Dades guardades a " + rutaTxt); // Mostra un missatge indicant que les dades s'han guardat correctament al fitxer de text
            } catch (IOException e) { // Captura l'excepció si hi ha un error en guardar al fitxer de text i mostra un missatge d'error
                System.out.println("Error en guardar al fitxer de text: " + e.getMessage());
            }
        }
    }

    /**
     * Desa l'objecte LlistaPacients en un fitxer binari serialitzat.
     */
    public static void guardarLlista(LlistaPacients sala, String rutaFitxer) { // Mètode per desar l'objecte LlistaPacients en un fitxer binari serialitzat
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaFitxer))) { // Crea un ObjectOutputStream per escriure l'objecte LlistaPacients al fitxer binari
            oos.writeObject(sala); // Escriu l'objecte LlistaPacients al fitxer binari
            System.out.println("Llista desada correctament a " + rutaFitxer);
        } catch (IOException e) { // Captura l'excepció si hi ha un error en desar la llista i mostra un missatge d'error
            System.out.println("Error en desar la llista: " + e.getMessage());
        }
    }

    /**
     * Carrega un objecte LlistaPacients des d'un fitxer serialitzat, o retorna null si no existeix.
     */
    public static LlistaPacients carregarLlista(String rutaFitxer) { // Mètode per carregar un objecte LlistaPacients des d'un fitxer serialitzat, o retorna null si no existeix
        LlistaPacients sala = null; // Inicialitza la variable sala a null, que es carregarà amb l'objecte LlistaPacients des del fitxer binari si existeix
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaFitxer))) { // Crea un ObjectInputStream per llegir l'objecte LlistaPacients des del fitxer binari
            Object obj = ois.readObject(); // Llegeix l'objecte des del fitxer binari i el guarda a la variable obj
            if (obj instanceof LlistaPacients) { // Comprova si l'objecte llegit és una instància de LlistaPacients
                System.out.println("Llista carregada des de " + rutaFitxer);
                sala = (LlistaPacients) obj; // Converteix l'objecte llegit a LlistaPacients i l'assigna a la variable sala
            }
        } catch (IOException | ClassNotFoundException e) { // Captura les excepcions si hi ha un error en carregar la llista i mostra un missatge d'error
            System.out.println("No s'ha pogut carregar la llista prèvia (" + e.getMessage() + "). Torna a introduïr el nom.");
        }
        return sala;
    }
}