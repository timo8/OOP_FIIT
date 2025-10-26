package zamestnanci;


import gasmeters.Gasmeter;
import gasmeters.MechanicGasmeter;

import gasmeters.SmartGasmeter;

import sales.Order;

public class Mechanic extends Person {
	private MechanicGasmeter []mg;
	private SmartGasmeter []sg;	
	private int OrderID;
	
	public Mechanic(String pName, String pPw) {
		super(pName, pPw);
		addCommand("work");
		addCommand("vypisC");	// vypise cenu plynomerov
	}
	
	/**
	 * Prekonanie metódy, výroba plynomerov
	 * @param o
	 */
	public void pracuj(Order o) {
		
		if(o.getOrderState() == 5) {
			System.out.println("Zakazka bola dokoncena");
			return;
			
		} else if(o.getOrderState() == 3) {
			System.out.println("Plynomery boli vyrobene a dodane na kontrolu");
			return;	
			
		} else if(o.getOrderState() == 0) {
			System.out.println("Skladnik este nedodal suciastky mechanikovi"); 
			return;
			
		} else if(o.getOrderState() == 1) {	
			System.out.println("Neboli dorucene suciastky k vyrobe smart plynomerov");
			return;
		}
		
		// vyroba mechanickych plynomerov
		mg = new MechanicGasmeter[o.getMechanicCount()];
		sg = new SmartGasmeter[o.getSmartCount()];
		
		for(int i = 0; i<o.getMechanicCount();i++)
		{
			this.mg[i] = new MechanicGasmeter();
		}
		
		// vyroba smart plynomerov
		for(int i = 0; i<o.getSmartCount(); i++)
		{
			this.sg[i] = new SmartGasmeter();
		}
		o.setOrderState(3);	// zakazku nastavime ze je pripravena na kontrolu
		
		System.out.println("Vyrobil som " + o.getMechanicCount() + " mechanickych a " + o.getSmartCount() + " smart plynomerov");
	}
	
	
	public MechanicGasmeter getMGasmeter(int i) { // odtialto bude brat kontroler plynomery, ktore bude testovat
		return mg[i];
	}
	
	
	public SmartGasmeter getSGasmeter(int i) {	// odtialto bude brat kontroler plynomery, ktore bude testovat
		return sg[i];
	}

	
	public int getOrderID() {
		return OrderID;
	}

	
	public void setOrderID(int orderID) {
		OrderID = orderID;
	}

	/**
	 * Oprava presnosti plynomerov
	 * @param g
	 */
	public void repair(Gasmeter g) {	// rozoberie a postavi plynomer znovu
		
		if(g instanceof MechanicGasmeter) {
			((MechanicGasmeter) g).setPresnost(((MechanicGasmeter) g).getPresnost() + 20);
		}else if (g instanceof SmartGasmeter){
			((SmartGasmeter) g).setPresnost(((SmartGasmeter) g).getPresnost() + 20);
		}
		
	}
	
	
	public void vypisCenu(Order o) {	// vypise cenu plynomerov: pocet * fixnaCena
		
		if(o.getOrderState() != 5) {
			System.out.println("Plynomery neboli este otestovane");
			return;
		}
		
		int pocetM = o.getMechanicCount();
		int pocetS = o.getSmartCount();
		
		int cenaM = 0;
		int cenaS = 0;
		
		for(int i = 0; i<pocetM; i++) {
			cenaM += this.mg[i].cena();
		}
		
		for(int i = 0; i<pocetS; i++) {
			cenaS += this.sg[i].cena();
		}
		
		System.out.println("Cena za mechanicke plynomery je: " + cenaM);
		System.out.println("Cena za smart plynomery je: " + cenaS);
		
	}
	
}
