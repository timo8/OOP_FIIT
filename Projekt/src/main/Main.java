package main;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

import controller.Helpers;
import controller.ObjectIO;
import sales.Order;
import zamestnanci.Manager;
import zamestnanci.Mechanic;
import zamestnanci.OrderController;
import zamestnanci.Person;
import zamestnanci.Tester;
import zamestnanci.Warehouseman;

public class Main {

	
	public static void main(String[] args) {
	
		Company firma = Company.getInstance();
		Helpers help = Helpers.getInstance();
		ObjectIO objectIO = new ObjectIO();	// serializable
		
		ArrayList<Order> objednavky = firma.getOrders(); // zoznam zakazok, cez ktore vieme potom prechadzat a manazer/kontroler zakazok ich vedia spravovat
		
		Person loggedPerson = null;
		
		Scanner sc = new Scanner(System.in);	//scanner
		
		String name = "";
		
		String command;
		
		firma.pridaj();
		
		ArrayList<String> otherCommands = new ArrayList<>();
		otherCommands.add("vypis");
		otherCommands.add("logout");
		otherCommands.add("koniec");
		
		int MechanicGasmeterCount = 0, SmartGasmeterCount = 0; // suciastky
		Order o = null;	
		
		while(true) {	
			if(loggedPerson != null)
			{
				System.out.println("\n-- Zadaj prikaz --");
				for(String c: loggedPerson.getAvailableCommands()) {
					System.out.print(c + " ");
				}
				
				System.out.println("\n-- Globalne prikazy --");
				
				for(String c: otherCommands) {
					System.out.print(c + " ");
				}
				
				System.out.println();
		
				command = sc.nextLine();
				
				if(otherCommands.contains(command)) {
					if(command.equals("vypis")) {
						
						firma.ShowEmployees();
						
					}else if(command.equals("koniec")) {
						
						break;	// koniec
						
					}else if(command.equals("logout")) {
						
						loggedPerson = null; // logout
						
					}
					
				}else if(loggedPerson.getAvailableCommands().contains(command)) {
					
					if(loggedPerson instanceof Manager) {	// manazer login
						
						Manager manager = (Manager) loggedPerson;
						
						if(command.equals("acceptOrder")){
							
							System.out.println("Zadaj pocet kusov mechanickych plynomerov");
							MechanicGasmeterCount = sc.nextInt();
							System.out.println("Zadaj pocet kusov smart plynomerov");
							SmartGasmeterCount = sc.nextInt();
							
							o = manager.createOrder(MechanicGasmeterCount, SmartGasmeterCount);
							
							if(o == null) continue;
							
							sc.nextLine();
							firma.addOrder(o);	// pridanie objednavok do array listu
							
						}else if(command.equals("work")) {
							
							objednavky = firma.getOrders();
							Order o2 = null;
							
							if(objednavky.size() <= 0) {
								System.out.println("zakazka neexistuje");
							    continue;
							}
							
							for(Order o1: objednavky) {
								manager.pracuj(o1);
								
								if(o2 != null && o2.getOrderState() == 6) {
									firma.removeOrder(o2);
									System.out.println("Zakazka bola vymazana z listu zakaziek");
								}
								o2 = o1;
							}
							
							if(o2 != null && o2.getOrderState() == 6) {
								firma.removeOrder(o2);
								System.out.println("Zakazka bola vymazana z listu zakaziek");
								o2 = null;
							}
							
							
						}else if(command.equals("restock")) {
							
							System.out.println("Zadaj pocet kusov mechanickych plynomerov na doplnenie: ");
							int mechAdd = sc.nextInt();
							System.out.println("Zadaj pocet kusov smart plynomerov na doplnenie: ");
							int smartAdd = sc.nextInt();
							manager.restock(mechAdd, smartAdd);
							
							sc.nextLine();
						}else if(command.equals("suciastky")) {
							
							manager.vypis();	// vypise pocet suciastok v sklade
							
						}else if(command.equals("pridaj")) {
							
							firma.pridaj();	// momentalne pridavame vsetkych rovnomerne
							
						}else if(command.equals("vyhod")) {
							
							firma.vyhod();	// vyhodi osobu z firmy
							
						}else if(command.equals("vypisZakazky")) {
							
							System.out.println("-- Momentalne spracovavane zakazky --");
							firma.showOrders();
							
						}else if(command.equals("vypisP")) {	// vypise poslednu spravenu zakazku
							
							System.out.println("-- Posledna splnena zakazka --");
							objectIO.showObjectFromFile();
							
						}
					}
					
					if(loggedPerson instanceof Warehouseman && !(loggedPerson instanceof Manager)) {	// skladnik login
						
						Warehouseman warehouseman = (Warehouseman) loggedPerson;
						o = firma.findOrder(warehouseman.getOrderID());	// nacitanie patricnej zakazky k osobe
						
						if(command.equals("work")){
							if(o != null) {
								warehouseman.pracuj(o);
							}else System.out.println("Zakazka neexistuje");
								
						}else if(command.equals("restock")) {
							
							System.out.println("Zadaj pocet kusov mechanickych plynomerov na doplnenie: ");
							int mechAdd = sc.nextInt();
							System.out.println("Zadaj pocet kusov smart plynomerov na doplnenie: ");
							int smartAdd = sc.nextInt();
							warehouseman.restock(mechAdd, smartAdd);
							
							sc.nextLine();
						}else if(command.equals("suciastky")) {
							warehouseman.vypis();
						}			
					}
					
				    if(loggedPerson instanceof Mechanic) {	// mechanik login
				    	
				     Mechanic mechanic = (Mechanic) loggedPerson;
				     o = firma.findOrder(mechanic.getOrderID()); // nacitanie patricnej zakazky
				     
				     if(command.equals("work")) {
				    	 
				    	 if(o != null) { 
				    	 mechanic.pracuj(o);
				    	 }else System.out.println("Zakazka neexistuje");
				    	 
				     } else if(command.equals("vypisC")) {	// vypise cenu zakazky
				    	 
				    	 if(o != null) { 
					    	 mechanic.vypisCenu(o);
					    	 }else System.out.println("Zakazka neexistuje"); 
				     }	     
				    }
				    
				    if(loggedPerson instanceof Tester) {  // tester login
				    	
				    	Tester tester = (Tester) loggedPerson;
				    	o = firma.findOrder(tester.getOrderID());	// nacitanie patricnej zakazky
				    	
				    	if(command.equals("work")) {
				    		if(o != null) {
				    			tester.pracuj(o);
				    		}else { 
				    			System.out.println("Zakazka neexistuje");
				    		}
				    	}
				    }
				   
				   if(loggedPerson instanceof OrderController) {	// kontroler zakaziek
					   
					   OrderController oc = (OrderController) loggedPerson;
				//	   o = firma.findOrder(o);
					   
					   if(command.equals("work")) {
						   if(o != null) {
							  
							  objednavky = firma.getOrders();
							  for(Order or: objednavky) {
							   oc.pracuj(or);	// prejde a vypise stav vsetkych objednavok
							  }
						   }else { 
				    			System.out.println("Zakazka neexistuje");
				    		}
					   }
					   
				   }
					
					
				}else {
					System.out.println("Zadal si zly prikaz");
				}
	
			}else{
				// LOGIN
				System.out.println("Zadaj login (manazer, skladnik, mechanik, kontroler, kontrolerPrevadzky): ");
				name = sc.nextLine();
				
				loggedPerson = help.login(name,firma);
				
				if(loggedPerson == null) {
					System.out.println("Zadal si zle udaje");
				}
				
			}
			
			
		}
	
			
		System.out.println("Ukoncovanie programu...");
		sc.close();
		try {
			ObjectIO.ObjectDelete innerObject = objectIO.new ObjectDelete();
			innerObject.deleteFile(); // vymaze subor so zakazkami
			TimeUnit.SECONDS.sleep(1);
			System.out.println("Koniec.");

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
