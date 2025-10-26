package zamestnanci;

import gasmeters.Gasmeter;
import gasmeters.MechanicGasmeter;
import gasmeters.SmartGasmeter;
import main.Company;
import sales.Order;

public class Tester extends Person {
	private Company firma = Company.getInstance();
	private Mechanic mechanic = null;
	private int OrderID;
	
	public Tester(String pName, String pPw) {
		super(pName, pPw);
		addCommand("work");
	}
	
	/**
	 * Prekonanie metÛdy, kontrolÈr plynomerov testuje kvalitu a presnosù plynomerov
	 * @param o
	 */
	public void pracuj(Order o) {
		
		if(o.getOrderState() == 2) {
			System.out.println("Mechanik este nevyrobil plynomery");
			return;
		}else if(o.getOrderState() == 0) {
			System.out.println("Skladnik este nedodal suciastky mechanikovi"); 
			return;
		}else if( o.getOrderState() == 1) {	
			System.out.println("Neboli dorucene suciastky k vyrobe smart plynomerov");
			return;
		}else if(o.getOrderState() == 5) {
			System.out.println("Zakazka je kompletna");
			return;
		}
		
		
		mechanic = firma.findMechanic(o);
		
		if(mechanic == null) {
			System.out.println("Nenasiel som ziadneho volneho mechanika na tuto pracu");
			return;
		}
		
		for(int i = 0; i<o.getMechanicCount(); i++) {
			test(mechanic, mechanic.getMGasmeter(i));
		}
		
		for(int i = 0; i<o.getSmartCount(); i++) {
			test(mechanic, mechanic.getSGasmeter(i));
		}
		
		o.setOrderState(5); // 5 = finish zakazky
		System.out.println("Otestoval som vsetky plynomery"); 
		
	}
	
	/**
	 * Testovanie plynomerov, nepresnÈ plynomery posiela mechanikovi na v˝robnej linke na opravu
	 * @param m
	 * @param g
	 */
	public void test(Mechanic m, Gasmeter g) {
		int pocetM = 0;
		int pocetS = 0;
		
		if(g instanceof MechanicGasmeter) {
			
			if(((MechanicGasmeter) g).getPresnost() < 30) {
					pocetM++;
					m.repair(g);
			}
			
		}else if(g instanceof SmartGasmeter) {
			
			if(((SmartGasmeter) g).getPresnost() < 30) {
				pocetS++;
				m.repair(g);
			}
			
		}
		
		System.out.println("Pocet potrebnych oprav mechanickych plynomerov: " + pocetM);
		System.out.println("Pocet potrebnych oprav smart plynomerov" + pocetS);
		
	}

	public int getOrderID() {
		return OrderID;
	}

	public void setOrderID(int orderID) {
		OrderID = orderID;
	}

}
