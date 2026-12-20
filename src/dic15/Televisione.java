package dic15;

public class Televisione {
	private int numeroCanale;
	private int annoRegistrazione;
	private int meseRegistrazione;
	private int giornoRegistrazione;
	private int oraRegistrazione;
	private int minutiRegistrazione;
	
	public int getNumeriCanali() {
		return numeroCanale;
	}
	
	public int getAnnoRegistrazione() {
		return annoRegistrazione;
	}
	
	public int getMeseRegistrazione() {
		return meseRegistrazione;
	}
	
	public int getGiornoRegistrazione() {
		return giornoRegistrazione;
	}
	
	public int getOraRegistrazione() {
		return oraRegistrazione;
	}
	
	public int getMinutiRegistrazione() {
		return minutiRegistrazione;
	}
	
	public void setNumeriCanali(int numeroCanale) {
		if (numeroCanale < 0) {
			System.out.println("Errore: i numeri canali non possono essere negativi");
			this.numeroCanale = 0;
		} else {
			this.numeroCanale = numeroCanale;
		}
	}
	
	public void setAnnoRegistrazione(int annoRegistrazione) {
		if (annoRegistrazione < 0) {
			System.out.println("Errore: l'anno non può essere negativo");
			this.annoRegistrazione = 0;
		} else {
			this.annoRegistrazione = annoRegistrazione;
		}
	}
	
	public void setMeseRegistrazione(int meseRegistrazione) {
	    if (meseRegistrazione < 1 || meseRegistrazione > 12) {
	        System.out.println("Errore: il mese deve essere compreso tra 1 e 12");
	        this.meseRegistrazione = 0;
	    } else {
	        this.meseRegistrazione = meseRegistrazione;
	    }
	}
	
	public void setGiornoRegistrazione(int giornoRegistrazione) {
	    if (giornoRegistrazione < 1 || giornoRegistrazione > 31) {
	        System.out.println("Errore: il giorno deve essere compreso tra 1 e 31");
	        this.giornoRegistrazione = 0;
	    } else {
	        this.giornoRegistrazione = giornoRegistrazione;
	    }
	}
	
	public void setOraRegistrazione(int oraRegistrazione) {
	    if (oraRegistrazione < 0 || oraRegistrazione > 23) {
	        System.out.println("Errore: l'ora deve essere compresa tra 0 e 23");
	        this.oraRegistrazione = 0;
	    } else {
	        this.oraRegistrazione = oraRegistrazione;
	    }
	}
	
	public void setMinutiRegistrazione(int minutiRegistrazione) { 
		if (minutiRegistrazione < 0 || minutiRegistrazione > 59) {
			System.out.println("Errore: i minuti non possono essere negativi");
			this.minutiRegistrazione = 0;
		} else {
			this.minutiRegistrazione = minutiRegistrazione;
		}
	}
	
}
