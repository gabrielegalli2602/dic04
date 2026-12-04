package dic04_esercizio;

public class Calendario {
	
	public int giorno;
	public String mese;
	
	public void mostraModulo() {
		
		switch(mese) {
		
		case "ottobre":
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			}	else {
					System.out.println("Corso non ancora avviato");
				}
			break;
			
		case "novembre":
			if (giorno<1 || giorno>30) {
				System.out.println("Data inesistente");
			}	else if (giorno<=3) {
					System.out.println("Corso non ancora avviato");
				}	else if (giorno==4) {
						System.out.println("DASA");
					}	else if (giorno<=24) {
							System.out.println("Web");
						}	else if (giorno==25) {
								System.out.println("GitHub");
							}	else {
									System.out.println("Java");
								}
			break;
		
		case "dicembre":
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			}	else if (giorno==8 || giorno>=24 && giorno<=31) {
					System.out.println("Festivi");
				}	else {
						System.out.println("Java");
					}
			break;
		
		case "gennaio":
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			}	else if (giorno<=6) {
					System.out.println("Festivi");
				}	else if (giorno<=10) {
						System.out.println("Java");
					}	else if (giorno>=11 && giorno<=25) {
							System.out.println("Database");
						}	else if (giorno<=27) {
								System.out.println("JDBC");
							}	else {
									System.out.println("AI");
								}
			break;
			
		case "febbraio":
			if (giorno<1 || giorno>28) {
				System.out.println("Data inesistente");
			}	else if (giorno<=2) {
					System.out.println("AI");
				}	else if (giorno<=16) {
						System.out.println("Spring");
					}	else if (giorno<=26) {
							System.out.println("Project Work");
						}	else {
								System.out.println("Corso terminato");
							}
			break;
		
		case "marzo":
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			}	else {
					System.out.println("Corso terminato");
				}
			break;
			
		case "aprile","giugno","settembre":
			if (giorno<1 || giorno>30) {
				System.out.println("Data inesistente");
			}	else {
					System.out.println("Corso non presente");
				}
		break;
		
		case "maggio","luglio","agosto":
			if (giorno<1 || giorno>31) {
				System.out.println("Data inesistente");
			}	else {
					System.out.println("Corso non presente");
				}
		break;
		
		default:
			System.out.println("Mese inesistente");
			break;
			
		}
		
	}

}
