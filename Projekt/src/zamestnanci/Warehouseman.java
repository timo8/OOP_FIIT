package zamestnanci;

import sales.Order;
import warehouse.Warehouse;

public class Warehouseman extends Person {
	Warehouse w = Warehouse.getInstance();
	private int OrderID;
	
	public Warehouseman(String pName, String pPw) {
		super(pName, pPw);
		addCommand("work");
		addCommand("restock");	// doplna suciastky do skladu
		addCommand("suciastky"); // vypise pocet suciastok zo skladu
	}

	public void vypis() {
		System.out.println(" -- Stav suciastok -- ");
		System.out.println("Pocet skrin: " + w.getChestParts());
		System.out.println("Pocet plastovych kusov: " + w.getPlasticParts());
		System.out.println("Pocet mechanickych meracov: " + w.getMechanicFlowMeter());
		System.out.println("Pocet digitalnych meracov: " +w.getDigitalFlowMeter());
	}
	
	/**
	 * Prekonanie metódy, skladník porovnáva a dodáva dostupné súèiastky na sklade mechanikovi na výrobnej linke
	 * @param o
	 */
	public void pracuj(Order o) { // na zaklade objednavky pozrie ze ci je dostatok suciastok v sklade, ak nie
								  // tak nam da vediet ze nieje a musime nasledne doplnit sklad
		int chestParts = w.getChestParts();
		int plasticParts = w.getPlasticParts();
		int digitalFM = w.getDigitalFlowMeter();
		int mechanicalFM = w.getMechanicFlowMeter();
		
		int mechanicG = o.getMechanicCount();
		int smartG = o.getSmartCount();
		
		
		if(o.getOrderState() == 5) {
			System.out.println("Zakazka bola dokoncena");
			return;
			
		} else if(o.getOrderState() == 3) {
			System.out.println("Plynomery boli vyrobene a dodane na kontrolu");
			return;
			
		} else if(o.getOrderState() == 2) {
			System.out.println("Suciastky boli dodane mechanikovi na vyrobnu linku");
			return;
		}
		
		
		
		
		if(o.getOrderState() == 0 && (mechanicG > 0) && ((plasticParts - mechanicG*2) >= 0) && ((mechanicalFM - mechanicG)>= 0) && ((chestParts - mechanicG) >= 0)){
		
			w.takeChestParts(mechanicG);
			w.takePlasticParts(mechanicG*2);
			w.takeMechanicFlowMeter(mechanicG);
			System.out.println("Suciastky na vyrobu "+ mechanicG + " mechanickych plynomerov som pracovnikovi na vyrobnej linke dostavil");
			
			o.setOrderState(1);
			
		}else if(mechanicG == 0)
		{
			System.out.println("----Neboli objednane ziadne mechanicke plynomery----");
		}else {
			System.out.println("--Nie je dostatok suciastok pre mechanicke plynomery--");	
			return;
		}
		
		if((smartG > 0) && ((plasticParts - smartG*2) >= 0) && ((digitalFM - smartG)>=0) && ((chestParts - mechanicG) >= 0) ) {
																				
			w.takeChestParts(smartG);
			w.takePlasticParts(smartG*2);
			w.takeDigitalFlowMeter(smartG);
			System.out.println("Suciastky na vyrobu "+ smartG +" smart plynomerov som pracovnikovi na vyrobnej linke dostavil");
			
		} else if(smartG == 0)
		{
			System.out.println("----Neboli objednane ziadne smart plynomery----");
		}else {
			System.out.println("--Nie je dostatok suciastok pre smart plynomery--");
			return;
		}
		
		o.setOrderState(2);
	}
	
	/**
	 * Doplnenie súèiastok do skladu
	 * @param mechanicG
	 * @param smartG
	 */
	public void restock(int mechanicG, int smartG) 
	{
		w.addChestParts(mechanicG + smartG);
		w.addDigitalFlowMeter(smartG);
		w.addMechanicFlowMeter(mechanicG);
		w.addPlasticParts((mechanicG+smartG)*2);
		System.out.println("Pridal si suciastky na vyrobu " + mechanicG + " kusov mechanickych a " + smartG + " kusov smart plynomerov" );
	}

	public int getOrderID() {
		return OrderID;
	}

	public void setOrderID(int orderID) {
		OrderID = orderID;
	}
	
	
}
