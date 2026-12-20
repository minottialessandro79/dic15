package dic15;

public class Rettangolo {
	public int base;
	public int altezza;
	
	public void impostaDimensioni(int b, int h) {
        base = b;
        altezza = h;
    }

    public Rettangolo(int b, int h) {
        base = b;
        altezza = h;
    }
    
    public void stampaArea() {
        int area = base * altezza;
        System.out.println("L'area del rettangolo è: " + area);
    }
    
    public void disegna() {
        for (int i = 0; i < altezza; i++) {
            for (int j = 0; j < base; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
