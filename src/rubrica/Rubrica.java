package rubrica;

import java.util.ArrayList;

public class Rubrica {

	private ArrayList<Contatto> contatti;

	public Rubrica() {
		this.contatti = new ArrayList<Contatto>();
	}

	public void aggiungiContatto(Contatto contatto) {

		contatti.add(contatto);

		System.out.println("Contatto aggiunto con successo!");

	}

	public void mostraContatti() {
		if (contatti.isEmpty()) {
			System.out.println("La rubrica è vuota.");
		} else {
			for (Contatto contatto : contatti) {
				System.out.println(contatto);

			}
		}
	}

	public void eliminaContatto(String nomeDaEliminare, String cognomeDaEliminare) {
		boolean trovato = false;

		for (int i = 0; i < contatti.size(); i++) {
			Contatto contatto = contatti.get(i);

			if (contatto.getNome().equalsIgnoreCase(nomeDaEliminare)
					&& contatto.getCognome().equalsIgnoreCase(cognomeDaEliminare)) {

				contatti.remove(i);
				trovato = true;
				System.out.println("Contatto eliminato con successo!");
				break;
			}
		}

		if (!trovato) {
			System.out.println("Contatto non trovato.");
		}
	}

	public void cercaContatto(String nomeDaCercare, String cognomeDaCercare) {

		boolean trovato = false;
		for (int i = 0; i < contatti.size(); i++) {
			Contatto contatto = contatti.get(i);
			if (contatto.getNome().equalsIgnoreCase(nomeDaCercare)
					&& contatto.getCognome().equalsIgnoreCase(cognomeDaCercare)) {
				System.out.println(contatto);
				trovato = true;
				break;
			}
		}
		if (!trovato) {
			System.out.println("Contatto non trovato");
		}

	}

	public void modificaContatto(String nomeDaCercare, String cognomeDaCercare, String nuovoTelefono,
			String nuovaEmail) {

		boolean trovato = false;
		for (int i = 0; i < contatti.size(); i++) {
			Contatto contatto = contatti.get(i);
			if (contatto.getNome().equalsIgnoreCase(nomeDaCercare)
					&& contatto.getCognome().equalsIgnoreCase(cognomeDaCercare)) {
				contatto.setTelefono(nuovoTelefono);
				contatto.setEmail(nuovaEmail);
				trovato = true;
				System.out.println("Contatto modificato");
				break;
			}
		}

		if (!trovato) {
			System.out.println("Contatto non trovato");
		}
	}

}
