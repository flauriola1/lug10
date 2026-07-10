package secondoEsercizio;

public class Clock {
	int ora;
	int minuti;
	
	public void displayPartOfDay()
	{
		if(ora >= 6 && minuti >=0 && ora <=11 && minuti <=59)
		{
			System.out.println("Mattina");
		}
		else if(ora >= 12 && minuti >=0 && ora <=17 && minuti <=59)
		{
			System.out.println("Pomeriggio");
		}
		else if(ora >= 18 && minuti >=0 && ora <=22 && minuti <=59)
		{
			System.out.println("Sera");
		}
		else if ((ora >= 23 || ora <= 5) && minuti >= 0 && minuti <= 59)
		{
		    System.out.println("Notte");
		}
		else {
			System.out.println("Errato");
		}
		
	}

}
