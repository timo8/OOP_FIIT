package zamestnanci;

import controller.ObjectIO;
import main.Company;
import sales.Order;

public class Manager extends Warehouseman  {
	private Company firma = Company.getInstance();
	
	public Manager(String pName, String pPw) {
		super(pName, pPw);
		addCommand("acceptOrder");
		addCommand("pridaj"); // prida ludi
		addCommand("vyhod");
		addCommand("vypisZakazky");
		addCommand("vypisP"); // vypise poslednu zakazku, ktora bola spracovana
		
	}

	/**
	 * Vytvorenie objednávky, ak sa nájdu dostupní zamestnanci, ktorí by spracovali danú zákazku
	 * @param mCount
	 * @param sCount
	 * @return
	 */
	public Order createOrder(int mCount, int sCount)
	{
		
		// najdeme volnych ludi na zakazku, inak sa zakazka nevytvori
		
		Warehouseman skladnik = null;
		Mechanic mechanik = null;
		Tester tester = null;
		

		skladnik = firma.findIDLEwarehouseman();
		mechanik = firma.findIDLEmechanic();
		tester = firma.findIDLEtester();
		
		// nenasli sme volnu osobu
		if(skladnik == null || mechanik == null || tester == null) {
			System.out.println("Zakazka nemohla byt vytvorena, nie su volni pracovnici");
			return null;
		}
		
		
		Order o = new Order(mCount, sCount);
		
		int cisloObjednavky = o.getOrderID();
		
		// priradenie cisla objednavky na zaklade ktorych budeme vediet cez main hladat a vykonavat ich order
		skladnik.setOrderID(cisloObjednavky);
		mechanik.setOrderID(cisloObjednavky);
		tester.setOrderID(cisloObjednavky);
		
		
		o.setOrderState(0); // 0 signalizuje ze zakazka vznikla
		return o;
	}
	
	/**
	 * Prekonanie metódy, manažér kontroluje stav zákazky, pri dokonèenej zákazke uvo¾ní zamestnancov, následne budú pripravený
	 * na ïalšiu zákazku
	 */
	public void pracuj(Order o) {
		
		ObjectIO objectIO = new ObjectIO();
		
		if(o == null) {
		    System.out.println("zakazka neexistuje");
		    return;
		}else if(o.getOrderState() == 5){
			
			objectIO.WriteObjectToFile(o); // serializacia, zapise sa spracovana zakazka do txt file
			
			Warehouseman skladnik = null;
			Mechanic mechanik = null;
			Tester tester = null;
			

			skladnik = firma.findWarehouseman(o);
			mechanik = firma.findMechanic(o);
			tester = firma.findTester(o);
			
			// nenasli sme osobu
			if(skladnik == null || mechanik == null || tester == null) {
				System.out.println("Pravdepodobna chyba behu programu");
				return;
			}
		
			System.out.println("Obdrzanie platby za zakazku...\nPracovnici su dostupni na dalsiu zakazku");
			
			o.setOrderState(6); // v maine porovname a vyhodime zakazku z arraylistu
			
		}else {
			System.out.println("Zakazka este nebola dokoncena, neobdrzal som platbu a nevyplatil som zamestnancov");
			return;
		}
		
		return;
	}
	
}
