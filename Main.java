package ecole;

public class Main {

	public static void main(String[] args) {
		
		Personne[] personnes = new Personne[4];

		Etudiant e1 = new Etudiant("Saidani", "amin", "amin@mail.com", "E001");
		e1.ajouterNote(14);
		e1.ajouterNote(15);
		personnes[0] = e1;
		 Etudiant e2 = new Etudiant("Gharbi", "Nour", "nour@mail.com", "E002");
	        e2.ajouterNote(12);
	        e2.ajouterNote(18);
	        personnes[1] = e2;
		personnes[2] = new Enseignant("Trabelsi", "Leila", "leila@mail.com", "Java", 120);
		personnes[3] = new Enseignant("Dridi","Hama", "dridi@gmail.com", "Maths", 90);
		
		for (Personne p : personnes) {
		    p.afficherInfos();
		    System.out.println("----------");
		}
	}

}
