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

    private static final String FITXER = "pacients_tractament.txt";
    private static final String FITXER_LLISTA = "llista_pacients.dat";
    private static final int CAPACITAT_INICIAL = 30;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LlistaPacients sala = carregarLlista(FITXER_LLISTA);

        if (sala == null) {
            sala = new LlistaPacients(CAPACITAT_INICIAL);
        }

        int opcio = -1;
        while (opcio != 0) {
            mostrarMenu();
            System.out.print("Escull una opció: ");
            try {
                opcio = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Introdueix un número vàlid.");
            }

            switch (opcio) {
                case 1:
                    afegirPacientMenu(sala, scanner);
                    break;
                case 2:
                    ferCribratgeMenu(sala, scanner);
                    break;
                case 3:
                    incrementarUrgenciaMenu(sala, scanner);
                    break;
                case 4:
                    atendrePacientMesUrgent(sala, FITXER);
                    break;
                case 5:
                    estadistiquesMenu(sala, scanner);
                    break;
                case 6:
                    guardarLlista(sala, FITXER_LLISTA);
                    break;
                case 0:
                    guardarLlista(sala, FITXER_LLISTA);
                    System.out.println("Sortint del programa...");
                    break;
                default:
                    System.out.println("Opció no vàlida.");
                    break;
            }
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ HOSPITAL ---");
        System.out.println("1. Afegir pacient");
        System.out.println("2. Fer cribratge per codi");
        System.out.println("3. Incrementar urgència a tots");
        System.out.println("4. Treure pacient més urgent i guardar al .txt");
        System.out.println("5. Estadístiques");
        System.out.println("6. Desar llista ara");
        System.out.println("0. Desar i sortir");
    }

    private static void afegirPacientMenu(LlistaPacients sala, Scanner scanner) {
        try {
            System.out.print("Categoria (Ginecologia, Cardiologia, Traumatologia, Altres): ");
            String categoria = scanner.nextLine();

            System.out.print("Codi: ");
            String codi = scanner.nextLine();

            System.out.print("Nom: ");
            String nom = scanner.nextLine();

            System.out.print("Edat: ");
            int edat = Integer.parseInt(scanner.nextLine());

            System.out.print("Al·lèrgia a medicaments (true/false): ");
            boolean alergia = Boolean.parseBoolean(scanner.nextLine());

            Pacient p = null;
            if (categoria.equalsIgnoreCase("Ginecologia")) {
                System.out.print("Primer fill (true/false): ");
                boolean primerFill = Boolean.parseBoolean(scanner.nextLine());
                System.out.print("Diabetis gestacional (true/false): ");
                boolean diabetis = Boolean.parseBoolean(scanner.nextLine());
                p = new Ginecologia(codi, nom, edat, alergia, primerFill, diabetis);
            } else if (categoria.equalsIgnoreCase("Cardiologia")) {
                System.out.print("Minuts des dels símptomes: ");
                int minuts = Integer.parseInt(scanner.nextLine());
                p = new Cardiologia(codi, nom, edat, alergia, minuts);
            } else if (categoria.equalsIgnoreCase("Traumatologia")) {
                System.out.print("Tipus de lesió: ");
                String lesio = scanner.nextLine();
                p = new Traumatologia(codi, nom, edat, alergia, lesio);
            } else if (categoria.equalsIgnoreCase("Altres")) {
                System.out.print("Motiu de consulta: ");
                String motiu = scanner.nextLine();
                p = new Altres(codi, nom, edat, alergia, motiu);
            } else {
                System.out.println("Categoria no reconeguda.");
                return;
            }

           sala.afegirPacient(p);
            System.out.println("Pacient afegit.");
        } catch (SalaPlenaException e) {
            System.out.println("Error: Sala plena.");
        } catch (NumberFormatException e) {
            System.out.println("Error en el format de les dades introduïdes.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Dades no vàlides.");
        }
    }

    private static void ferCribratgeMenu(LlistaPacients sala, Scanner scanner) {
        System.out.print("Codi del pacient: ");
        String codi = scanner.nextLine();
        if (sala.assignarGrauUrgencia(codi)) {
            System.out.println("Cribratge assignat.");
        } else {
            System.out.println("No s'ha trobat el pacient.");
        }
    }

    private static void incrementarUrgenciaMenu(LlistaPacients sala, Scanner scanner) {
        try {
            System.out.print("Punts a incrementar: ");
            double punts = Double.parseDouble(scanner.nextLine());
            sala.incrementarUrgenciaPacient(punts);
            System.out.println("Urgència incrementada a tots.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void estadistiquesMenu(LlistaPacients sala, Scanner scanner) {
        System.out.print("Especialitat per consultar urgència més alta: ");
        String esp = scanner.nextLine();
        System.out.println("Urgència més alta: " + sala.urgenciamesAlta(esp));

        System.out.println("Dones amb diabetis gestacional: " + sala.donesDiabetisGestacional());
        System.out.println("Pacients amb al·lèrgies: " + sala.QuantsAlergics());
    }
    

    /**
     * Treu el pacient més urgent, el mostra per pantalla i l'afegeix al fitxer de text.
     */
    public static void atendrePacientMesUrgent(LlistaPacients sala, String rutaTxt) {
        Pacient mesUrgent = sala.treurePacientMesUrgent();

        if (mesUrgent == null) {
            System.out.println("No hi ha pacients a la sala d'espera.");
        } else {
            System.out.println("Pacient que entra a tractament:");
            System.out.println(mesUrgent);

            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(rutaTxt, true)))) {
                pw.println(mesUrgent.toString());
                System.out.println("Dades guardades a " + rutaTxt);
            } catch (IOException e) {
                System.out.println("Error en guardar al fitxer de text: " + e.getMessage());
            }
        }
    }

    /**
     * Desa l'objecte LlistaPacients en un fitxer binari serialitzat.
     */
    public static void guardarLlista(LlistaPacients sala, String rutaFitxer) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaFitxer))) {
            oos.writeObject(sala);
            System.out.println("Llista desada correctament a " + rutaFitxer);
        } catch (IOException e) {
            System.out.println("Error en desar la llista: " + e.getMessage());
        }
    }

    /**
     * Carrega un objecte LlistaPacients des d'un fitxer serialitzat, o retorna null si no existeix.
     */
    public static LlistaPacients carregarLlista(String rutaFitxer) {
        LlistaPacients sala = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaFitxer))) {
            Object obj = ois.readObject();
            if (obj instanceof LlistaPacients) {
                System.out.println("Llista carregada des de " + rutaFitxer);
                sala = (LlistaPacients) obj;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No s'ha pogut carregar la llista prèvia (" + e.getMessage() + "). Es crea una de nova.");
        }
        return sala;
    }
}