package dic15;

import java.util.Scanner;
import java.util.ArrayList;

public class TelevisioneTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		ArrayList<Televisione> listaTelevisioni = new ArrayList<>();
		
		int scelta;
		
		do {
			System.out.println("(1) Inserisci canale");
			System.out.println("(2) Riepilogo canale");
			System.out.println("(3) Esci");
			scelta = input.nextInt();
			
			switch(scelta) {
			case 1:
				Televisione miaTelevisione = new Televisione();
			    System.out.print("Numero del canale: ");
			    int numeri = input.nextInt();

			    while (numeri < 0) {
			        System.out.print("Numero negativo. Riprova: ");
			        numeri = input.nextInt();
			    }
			    miaTelevisione.setNumeriCanali(numeri);

			    System.out.print("Anno: ");
			    int anno = input.nextInt();

			    while (anno < 0) {
			        System.out.print("L'anno non può essere negativo. Riprova: ");
			        anno = input.nextInt();
			    }
			    miaTelevisione.setAnnoRegistrazione(anno);

			    System.out.print("Mese: ");
			    int mese = input.nextInt();

			    while (mese < 1 || mese > 12) {
			        System.out.print("Mese non valido. Riprova: ");
			        mese = input.nextInt();
			    }
			    miaTelevisione.setMeseRegistrazione(mese);

			    System.out.print("Giorno: ");
			    int giorno = input.nextInt();

			    while (giorno < 1 || giorno > 31) {
			        System.out.print("Giorno non valido. Riprova: ");
			        giorno = input.nextInt();
			    }
			    miaTelevisione.setGiornoRegistrazione(giorno);

			    System.out.print("Ora: ");
			    int ora = input.nextInt();

			    while (ora < 0 || ora >= 24) {
			        System.out.print("Ora non valida. Riprova: ");
			        ora = input.nextInt();
			    }
			    miaTelevisione.setOraRegistrazione(ora);

			    System.out.print("Minuti: ");
			    int minuti = input.nextInt();

			    while (minuti < 0 || minuti > 59) {
			        System.out.print("Minuti non validi. Riprova: ");
			        minuti = input.nextInt();
			    }
			    miaTelevisione.setMinutiRegistrazione(minuti);
			    listaTelevisioni.add(miaTelevisione);
			    break;
				
			case 2:
			    System.out.println("\n--- Riepilogo registrazioni ---");

			    for (int i = 0; i < listaTelevisioni.size(); i++) {

			        Televisione t = listaTelevisioni.get(i);

			        System.out.println("\nRegistrazione " + (i + 1));
			        System.out.println("Numero canale: " + t.getNumeriCanali());
			        System.out.println("Anno: " + t.getAnnoRegistrazione());
			        System.out.println("Mese: " + t.getMeseRegistrazione());
			        System.out.println("Giorno: " + t.getGiornoRegistrazione());
			        System.out.println("Ora: " + t.getOraRegistrazione());
			        System.out.println("Minuti: " + t.getMinutiRegistrazione());
			    }
			    break;
				
			case 3:
				System.out.println("Buona giornata");
				break;
			default:
				System.out.println("Non valido");
			}
		} while (scelta != 3);
		
		input.close();
		System.exit(0);
	}

}
