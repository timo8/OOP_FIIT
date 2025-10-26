package controller;

import java.util.Scanner;

import main.Company;
import zamestnanci.Person;
import zamestnanci.Manager;
import zamestnanci.Mechanic;
import zamestnanci.OrderController;
import zamestnanci.Tester;
import zamestnanci.Warehouseman;

public class Helpers {
	private static Helpers instance = null; 
	
	private Helpers() {
		
	}
	
	public static Helpers getInstance() {
		if(instance == null)
		{
			instance = new Helpers();
		}
		
		return instance;
	}

	/**
	 * Metóda na kontrolu zadávaných údajov, kontroluje sa vstup
	 * @param name
	 * @return
	 */
	public String zadajLogin(String name) { 	// kontrola zadavanych udajov 
		Scanner sc = new Scanner(System.in);
		
		boolean lg = false;
		
		while(lg == false) {
			
			try {	
			 name = sc.nextLine();
				if( name.matches(".*\\d+.*")) {	// obsahuje cislo
					lg = false;
					throw new Exception("Meno obsahuje cislo\nZadaj meno a heslo (podseba)");
				}
				lg = true;
			} 	catch(Exception e){
		    	System.out.println(e.toString());
		    //	sc.next();
			}
		}	
		
		return name;
	}
	
	/**
	 * Prihlasovací systém, na základe daného mena h¾adá v zozname zamestnancov zhody, následne po zadaní správneho hesla
	 * vracia objekt typu Person
	 * @param name
	 * @param c
	 * @return
	 */
	public Person login(String name,Company c) {
		
		Scanner sc = new Scanner(System.in);
	//	System.out.println("Zadaj login (manazer, skladnik, mechanik, kontroler): ");
	//	String name = sc.nextLine();
		
		String pw;
		
		if(name.equals("manazer")) {	
			
			System.out.println("Zadaj meno:");
			name = sc.nextLine();
		
			for(Manager x: c.getManagers())
			{
				if(x.getName().equals(name))	// nasli sme zhodu
				{
					System.out.println("Zadaj heslo:");
					pw = sc.nextLine();
					if(x.getPw().equals(pw))
					{
						System.out.println("Prihlasenie bolo uspesne");
						
						return x;
					}else {
						System.out.println("Zadali ste zle heslo");
						return null;
					}
				}
			}
		}else if(name.equals("skladnik"))
		{
			System.out.println("Zadaj meno:");
			name = sc.nextLine();
			
			for(Warehouseman x: c.getWarehousemen())
			{
				if(x.getName().equals(name))	// nasli sme zhodu
				{
					System.out.println("Zadaj heslo:");
					pw = sc.nextLine();
					if(x.getPw().equals(pw))
					{
						System.out.println("Prihlasenie bolo uspesne");
						
						return x;
					}else { System.out.println("Zadali ste zle heslo"); 
					return null;
					}
				}
			}	
		}else if(name.equals("mechanik"))
		{
			System.out.println("Zadaj meno:");
			name = sc.nextLine();
			
			for(Mechanic x: c.getMechanics())
			{
				if(x.getName().equals(name))	// nasli sme zhodu
				{
					System.out.println("Zadaj heslo:");
					pw = sc.nextLine();
					if(x.getPw().equals(pw))
					{
						System.out.println("Prihlasenie bolo uspesne");
						
						return x;
					}else { 
					System.out.println("Zadali ste zle heslo"); 
					return null;
					}
				}
			}
		}else if(name.equals("kontroler")) {
			System.out.println("Zadaj meno:");
			name = sc.nextLine();
			
			for(Tester x: c.getTesters())
			{
				if(x.getName().equals(name))	// nasli sme zhodu
				{
					System.out.println("Zadaj heslo:");
					pw = sc.nextLine();
					if(x.getPw().equals(pw))
					{
						System.out.println("Prihlasenie bolo uspesne");
						
						return x;
					}else { System.out.println("Zadali ste zle heslo"); 
						
						return null;
					}
				}
			}
		}else if(name.equals("kontrolerPrevadzky")) {
			
			System.out.println("Zadaj meno:");
			name = sc.nextLine();
			
			for(OrderController x: c.getControllers())
			{
				if(x.getName().equals(name))	// nasli sme zhodu
				{
					System.out.println("Zadaj heslo:");
					pw = sc.nextLine();
					if(x.getPw().equals(pw))
					{
						System.out.println("Prihlasenie bolo uspesne");
						
						return x;
					}else { System.out.println("Zadali ste zle heslo"); 
						
						return null;
					}
				}
			}
			
		} else {
			System.out.println("login neexistuje");
			
			return null;
		}
		
		return null;
	}
	
	
}
