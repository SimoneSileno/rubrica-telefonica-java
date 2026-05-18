package rubrica;

public class Contatto {

	private String nome;
	private String cognome;
	private String telefono;
	private String email;

	public Contatto(String nome, String cognome, String telefono, String email) {
		this.nome = nome;
		this.cognome = cognome;
		this.telefono = telefono;
		this.email = email;
	}

	public String getNome() {
		return nome;
	}

	public String getCognome() {
		return cognome;
	}

	public String getTelefono() {
		return telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setTelefono(String nuovoTelefono) {
		this.telefono = nuovoTelefono;
	}

	public void setEmail(String nuovaEmail) {
		this.email = nuovaEmail;
	}

	@Override
	public String toString() {
		return "Nome: " + nome + " | Cognome: " + cognome + " | Telefono: " + telefono + " | Email: " + email;
	}

}
