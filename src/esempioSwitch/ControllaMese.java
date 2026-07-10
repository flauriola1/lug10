package esempioSwitch;

public class ControllaMese {
	public int mese;

	public void calcolaGiorni() 
	{
		switch(mese)
		{ // nelle parentesi tonde metto l'entita
		case 1: //gennaio
		case 3: // marzo
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			System.out.println("Ci sono 31 Giorni in questo mese");
			break; // con break esco dallo switch senza effettuare altri confronti inutili
		case 2:
			System.out.println("Ci sono 28 o 29 giorni in questo mese");
		case 4:
		case 6:
		case 9:
		case 11:
			System.out.println("Ci sono 30 giorni in questo mese");
			break;
		default: //sarebbe l'else
			System.out.println("Numero del mese errato");
		}
	}
}
