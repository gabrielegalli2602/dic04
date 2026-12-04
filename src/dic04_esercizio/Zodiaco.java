package dic04_esercizio;

public class Zodiaco {

	public int giorno;
	public String mese;

	public void mostraSegno() {

		if (mese.equals("gennaio")) {
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			} else if (giorno <= 19) {
				System.out.println("Capricorno");
			} else {
				System.out.println("Acquario");
			}

		} else if (mese.equals("febbraio")) {
			if (giorno<1 || giorno>28) {
				System.out.println("Data inesistente");
			} else if (giorno <= 18) {
				System.out.println("Acquario");
			} else {
				System.out.println("Pesci");
			}

		} else if (mese.equals("marzo")) {
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			} else if (giorno <= 18) {
				System.out.println("Acquario");
			} else {
				System.out.println("Pesci");
			}

		} else if (mese.equals("aprile")) {
			if (giorno<1 || giorno>30) {
				System.out.println("Data inesistente");
			} else if (giorno <= 19) {
				System.out.println("Ariete");
			} else {
				System.out.println("Toro");
			}

		} else if (mese.equals("maggio")) {
			if (giorno<1 || giorno>30) {
				System.out.println("Data inesistente");
			} else if (giorno <= 20) {
				System.out.println("Toro");
			} else {
				System.out.println("Gemelli");
			}

		} else if (mese.equals("giugno")) {
			if (giorno<1 || giorno>30) {
				System.out.println("Data inesistente");
			} else if (giorno <= 20) {
				System.out.println("Gemelli");
			} else {
				System.out.println("Cancro");
			}

		} else if (mese.equals("luglio")) {
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			} else if (giorno <= 22) {
				System.out.println("Cancro");
			} else {
				System.out.println("Leone");
			}

		} else if (mese.equals("agosto")) {
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			} else if (giorno <= 22) {
				System.out.println("Leone");
			} else {
				System.out.println("Vergine");
			}

		} else if (mese.equals("settembre")) {
			if (giorno<1 || giorno>30) {
				System.out.println("Data inesistente");
			} else if (giorno <= 22) {
				System.out.println("Vergine");
			} else {
				System.out.println("Bilancia");
			}

		} else if (mese.equals("ottobre")) {
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			} else if (giorno <= 22) {
				System.out.println("Bilancia");
			} else {
				System.out.println("Scorpione");
			}

		} else if (mese.equals("novembre")) {
			if (giorno<1 || giorno>30) {
				System.out.println("Data inesistente");
			} else if (giorno <= 21) {
				System.out.println("Scorpione");
			} else {
				System.out.println("Saggittario");
			}

		} else if (mese.equals("dicembre")) {
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			} else if (giorno <= 21) {
				System.out.println("Saggittario");
			} else {
				System.out.println("Capricorno");
			}

		} else {
			System.out.println("Mese inesistente");
		}

	}

}
