package secondoEsercizio;

public class Clock {
	int ora;
	int minuti;
	
	public void displayPartOfDay()
	{
		if (ora < 0 || ora > 23 || minuti < 0 || minuti > 59) {
			System.out.println("Errato");
		}
		else if (ora >= 6 && ora <= 11) {
			System.out.println("Mattina");
		}
		else if (ora >= 12 && ora <= 17) {
			System.out.println("Pomeriggio");
		}
		else if (ora >= 18 && ora <= 22) {
			System.out.println("Sera");
		}
		else {
			System.out.println("Notte");
		}
	}
}