package dic15;

public class RettangoloTest {

	public static void main(String[] args) {
		Rettangolo mioRettangolo = new Rettangolo(1, 1);
		
		mioRettangolo.impostaDimensioni(8, 4);
		
		System.out.println("PRIMO RETTANGOLO");
		mioRettangolo.stampaArea();
		mioRettangolo.disegna();
		
		Rettangolo mioRettangolo2 = new Rettangolo(5, 3);
		 
		System.out.println("\nSECONDO RETTANGOLO");
		mioRettangolo2.stampaArea();
		mioRettangolo2.disegna();
	}

}
