package zamestnanci;

import controller.ObjectIO;
import sales.Order;

public interface Iwork {
	default void pracuj(Order o) {
		
		
		if(o.getOrderState() == 0) {	// vznikla zakazka
			
			System.out.println("Zakazka vznikla, skladnik musi dorucit suciastky");
			
		}else if(o.getOrderState() == 2) {	// skladnik ju spracoval
			
			System.out.println("Skladnik doviezol suciastky mechanikovi");
			
		}else if(o.getOrderState() == 3) {	// mechanik ju spracoval
			
			System.out.println("Mechanik vyrobil plynomery");
			
		}else if(o.getOrderState() == 5) {	// dokoncena zakazka
			
			System.out.println("Zakazka bola dokoncena, pripravena pre potvrdenie manazerom");
			ObjectIO objectIO = new ObjectIO();
			objectIO.WriteObjectToFile(o);
			
		} else if (o.getOrderState() == 1) {	// skladnik nedodal vsetky suciastky
			System.out.println("Skladnik nedoviezol suciastky na vyrobu smart plynomerov");
		}
	}
}
