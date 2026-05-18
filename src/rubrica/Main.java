package rubrica;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Rubrica rubrica = new Rubrica();

		boolean continua = true;
		int scelta;
		do {
			System.out.println("=== RUBRICA ===");
			System.out.println("Seleziona l'operazione da svolgere (1-5)");
			System.out.println("1) Aggiungi Contatto");
			System.out.println("2) Elimina contatto ");
			System.out.println("3) Cerca Contatto");
			System.out.println("4) Modifica Contatto");
			System.out.println("5) Mostra lista Contatti");

			scelta = scanner.nextInt();
			scanner.nextLine();

			switch (scelta) {

			case 1:
				String aggiuntaNome;
				String aggiuntaCognome;
				String aggiuntaTelefono;
				String aggiuntaEmail;
				System.out.print("Scrivi il nome del contatto da aggiungere: ");
				aggiuntaNome = scanner.nextLine().trim();
				System.out.print("Scrivi il cognome: ");
				aggiuntaCognome = scanner.nextLine().trim();
				System.out.print("Scrivi il numero di telefono:");
				aggiuntaTelefono = scanner.nextLine().trim();
				System.out.print("Scrivi l'email: ");
				aggiuntaEmail = scanner.nextLine().trim();
				Contatto nuovoContatto = new Contatto(aggiuntaNome, aggiuntaCognome, aggiuntaTelefono, aggiuntaEmail);
				rubrica.aggiungiContatto(nuovoContatto);
				break;
			case 2:
				String nome;
				String cognome;
				System.out.print("Scrivi il nome del contatto da eliminare:");
				nome = scanner.nextLine().trim();
				System.out.print("Scrivi il cognome del contatto da eliminare:");
				cognome = scanner.nextLine().trim();
				rubrica.eliminaContatto(nome, cognome);
				break;
			case 3:
				String cercaNome;
				String cercaCognome;
				System.out.print("Scrivi il nome del contatto da cercare:");
				cercaNome = scanner.nextLine().trim();
				System.out.print("Scrivi il cognome del contatto da cercare:");
				cercaCognome = scanner.nextLine().trim();
				rubrica.cercaContatto(cercaNome, cercaCognome);
				break;
			case 4:
				String nomeContatto;
				String cognomeContatto;
				String telefonoContatto;
				String emailContatto;
				System.out.print("Scrivi il nome del contatto da modificare: ");
				nomeContatto = scanner.nextLine().trim();
				System.out.print("Scrivi il cognome del contatto da modificare: ");
				cognomeContatto = scanner.nextLine().trim();
				System.out.print("Scrivi il suo nuovo numero del telefono: ");
				telefonoContatto = scanner.nextLine().trim();
				System.out.print("Scrivi la sua nuova Email: ");
				emailContatto = scanner.nextLine().trim();
				rubrica.modificaContatto(nomeContatto, cognomeContatto, telefonoContatto, emailContatto);
				break;
			case 5:
				rubrica.mostraContatti();
				break;
			default:
				System.out.println("Numero non valido");
			}

			String altraOperazione;
			System.out.println("Vuoi fare un'altra operazione ? (s/n)");
			altraOperazione = scanner.nextLine().trim();
			if (altraOperazione.equalsIgnoreCase("n")) {
				continua = false;
				System.out.println("Uscita dal Programma...");
			}

		} while (continua);

		scanner.close();

	}

}
