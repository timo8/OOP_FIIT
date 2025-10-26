package gasmeters;

import java.util.Random;

public class SmartGasmeter extends Gasmeter implements IValue{
	private static final int cena = 8;
	
	public SmartGasmeter() {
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
	 * Prekonaná metóda, vypoèíta sa cena plynomeru na základe jeho presnosti a ceny
	 */
	@Override
	public int cena() {
		
		return this.getPresnost()*cena; // vratime hodnotu plynomeru = cena * prenost;
	}
}
