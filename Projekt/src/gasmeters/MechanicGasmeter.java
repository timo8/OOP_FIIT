package gasmeters;

import java.util.Random;

public class MechanicGasmeter extends Gasmeter implements IValue{
	private static final int cena = 6;
	
	/**
	 * Vytvorenie mechanického plynomeru
	 */
	public MechanicGasmeter() {
		Random rand = new Random();
		this.presnost = rand.nextInt(100);
	}

	public int getPresnost() {
		return this.presnost;
	}

	public void setPresnost(int presnost) {
		this.presnost = presnost;
	}

	/**
	 * Prekonaná metóda, vypoèíta sa cena na základe ceny plynomeru a jeho presnosti
	 */
	@Override
	public int cena() {
		
		return this.getPresnost()*cena;	// vratime hodnotu plynomeru = cena * presnost
	}

}
