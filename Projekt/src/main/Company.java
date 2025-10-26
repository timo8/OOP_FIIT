package main;

import java.util.ArrayList;

import java.util.Scanner;

import controller.Helpers;
import sales.Order;
import zamestnanci.*;

public class Company {	
	private static Company instance = null;
	private ArrayList<Manager> managers = new ArrayList<>();
	private ArrayList<Warehouseman> warehousemen = new ArrayList<>();
	private ArrayList<Mechanic> mechanics = new ArrayList<>();
	private ArrayList<Tester> testers = new ArrayList<>();
	private ArrayList<OrderController> OrderControllers = new ArrayList<>();
	private ArrayList<Order> orders = new ArrayList<>();
	
	private Company() {
		
	}
	
	public static Company getInstance() {
		if(instance == null)
		{
			instance = new Company();
		}
		
		return instance;
	}
	
	/**
	 * Vypísanie všetkých pracovníkov vo firme
	 */
	public void ShowEmployees() {
		System.out.println("----- Zamestnanci -----");
		
		System.out.println("Manazeri: ");
		for(Manager m: managers) {
			System.out.println("Meno: " + m.getName());
		}
		
		System.out.println("Skladnici: ");
		for(Warehouseman w: warehousemen) {
			System.out.println("Meno: " + w.getName());
		}
		
		System.out.println("Mechanici: ");
		for(Mechanic mech: mechanics) {
			System.out.println("Meno: " + mech.getName());
		}
		
		System.out.println("Kontroleri: ");
		for(Tester t: testers){
			System.out.println("Meno: " + t.getName());
		}
		
		System.out.println("Kontroleri prevadzky: ");
		for(OrderController oc: OrderControllers){
			System.out.println("Meno: " + oc.getName());
		}
	}
	
	// najdi volneho pracovnika mechanika
	/**
	 * H¾adanie dostupného mechanika
	 * @return
	 */
	public Mechanic findIDLEmechanic() {
		
		for(Mechanic mech: mechanics) {
			
			if(mech.getPersonState() == PersonState.IDLE) {
				mech.setPersonState(PersonState.BUSY);
				return mech;
			}
		}
		
		return null;
	}
	
	/**
	 * H¾adanie dostupného skladníka
	 * @return
	 */
	public Warehouseman findIDLEwarehouseman() {
		
		for(Warehouseman w: warehousemen) {
			
			if(w.getPersonState() == PersonState.IDLE) {
				w.setPersonState(PersonState.BUSY);
				return w;
			}
		}
		
		return null;
	}
	
	/**
	 * H¾adanie dostupného kontroléra plynomerov
	 * @return
	 */
	public Tester findIDLEtester() {
		
		for(Tester t: testers) {
			
			if(t.getPersonState() == PersonState.IDLE) {
				t.setPersonState(PersonState.BUSY);
				return t;
			}
		}
		
		return null;
	}
	
	public void addManager(Manager m) {
		this.managers.add(m);
	}
	
	public void addWarehouseman(Warehouseman w) {
		this.warehousemen.add(w);
	}
	
	public void addMechanic(Mechanic mech) {
		this.mechanics.add(mech);
	}
	
	public void addTester(Tester t) {
		this.testers.add(t);
	}
	
	public void addController(OrderController oc) {
		this.OrderControllers.add(oc);
	}
	
	public ArrayList<OrderController> getControllers(){
		return OrderControllers;
	}
	
	public ArrayList<Manager> getManagers(){
		return managers;
	}
	
	public ArrayList<Warehouseman> getWarehousemen(){
		return warehousemen;
	}
	
	public ArrayList<Mechanic> getMechanics(){
		return mechanics;
	}
	
	public ArrayList<Tester> getTesters(){
		return testers;
	}
	
	public ArrayList<Order> getOrders() {
		return orders;
	}

	public void addOrder(Order o) {
		this.orders.add(o);
	}
	
	public void removeOrder(Order o) {
		this.orders.remove(o);
	}
	
	public Order findOrder(int ID) {	// hladame zakazku ku ktorej je pracovnik priradeni
		
		for(Order o: orders) {
			if(o.getOrderID() == ID)
			{
				return o;
			}
		}
		return null;
	}
	
	/**
	 * Vypísanie všetkých existujúcich zákaziek
	 */
	public void showOrders() {	// vypisanie zakazok
		
		if(orders.isEmpty()) {
			System.out.println("Neboli vytvorene ziadne zakazky");
			return;
		}
		
		orders.forEach(o-> {
			System.out.println("ID: "+ o.getOrderID() + "\n Pocet mech. pl.: " + o.getMechanicCount() +
					" \nPocet smart pl.: " + o.getSmartCount() + " \nvo fazi " + o.getOrderState());
		});
	
	}
	
	/**
	 * H¾adanie mechanika prideleného k danej zákazke, následne ho uvo¾níme
	 * @param o
	 * @return
	 */
	public Mechanic findMechanic(Order o) {
		
		for(Mechanic m1: mechanics) {
			if(m1.getOrderID() == o.getOrderID())
			{
				m1.setPersonState(PersonState.IDLE);
				return m1;
			}
		}
		
		return null;
	}
	
	/**
	 * H¾adanie skladníka prideleného k danej zákazke, následne ho uvo¾níme
	 * @param o
	 * @return
	 */
	public Warehouseman findWarehouseman(Order o) {
		
		for(Warehouseman w1: warehousemen) {
			if(w1.getOrderID() == o.getOrderID()) {
				w1.setPersonState(PersonState.IDLE);
				return w1;
			}
		}
		
		return null;
	}
	
	/**
	 * H¾adanie kontroléra plynomerov prideleného k danej zákazke, následne ho uvo¾níme
	 * @param o
	 * @return
	 */
	public Tester findTester(Order o) {
		
		for(Tester t1: testers) {
			if(t1.getOrderID() == o.getOrderID()) {
				t1.setPersonState(PersonState.IDLE);
				return t1;
			}
		}
		
		return null;
	}
	
	/**
	 * Pridanie zamestnancov do firmy
	 */
	public void pridaj() {
	
		Helpers help = Helpers.getInstance();
		Company firma = Company.getInstance();
		
		Scanner sc = new Scanner(System.in);
		String name = "";
		String pw = "";
		
		System.out.println("Vytvorenie manazera\nZadaj meno a heslo (podseba)");
		
		name = help.zadajLogin(name);
	
		pw = sc.nextLine();
		
		Manager m = new Manager(name,pw); 
		firma.addManager(m);
		
		System.out.println("Vytvorenie skladnika\nZadaj meno a heslo");
		name = help.zadajLogin(name);
		pw = sc.nextLine();
		Warehouseman w = new Warehouseman(name,pw);
		firma.addWarehouseman(w);
		w.setPersonState(PersonState.IDLE);
		
		System.out.println("Vytvorenie kontrolera\nZadaj meno a heslo");
		name = help.zadajLogin(name);
		pw = sc.nextLine();
		Tester t = new Tester(name,pw);
		firma.addTester(t);
		t.setPersonState(PersonState.IDLE);
		
		System.out.println("Vytvorenie mechanika\nZadaj meno a heslo");
		name = help.zadajLogin(name);
		pw = sc.nextLine();
		Mechanic mech = new Mechanic(name,pw);
		firma.addMechanic(mech);
		mech.setPersonState(PersonState.IDLE);
		
		System.out.println("Vytvorenie kontrolera prevadzky\nZadaj meno a heslo");
		name = help.zadajLogin(name);
		pw = sc.nextLine();
		OrderController oc = new OrderController(name,pw);
		firma.addController(oc);
		oc.setPersonState(PersonState.IDLE);
	}
	
	/**
	 * Vyhadzovanie daného zamestnanca z firmy
	 */
	public void vyhod() {
		
		Scanner sc = new Scanner(System.in);
		String command;
		
		System.out.println("Zadaj aky typ pracovnika chces vyhodit\n manazer - skladnik - mechanik - kontroler - kontrolerZakazky");
		command = sc.nextLine();
		
		switch(command) {	// treba zadat meno, a potom sa vyhodi
		case "manazer":
		
			System.out.println("Zadaj meno manazera");
			command = sc.nextLine();
		
			for(Manager m: managers) {
				if(command.equals(m.getName()))	// nasli sme zhodu
				{
					managers.remove(m);	// vyhodili sme ho
					break;
				}
			}
			break;
			
		case "skladnik":
			
			System.out.println("Zadaj meno skladnika");
			command = sc.nextLine();
			
			for(Warehouseman w: warehousemen) {
				if(command.equals(w.getName()) && w.getPersonState() != PersonState.BUSY)
				{
					warehousemen.remove(w);	// vyhodili sme skladnika
					break;
				}else
				{
					System.out.println("Skladnika je prave zanezpradneny, neda sa vyhodit.");
				}
			}
			break;
		case "mechanik":
			
			System.out.println("Zadaj meno mechanika");
			command = sc.nextLine();
			
			for(Mechanic m: mechanics) {
				if(command.equals(m.getName()) && m.getPersonState() != PersonState.BUSY)
				{
					mechanics.remove(m);	// vyhodili sme mechanika
					break;
				}else
				{
					System.out.println("Mechanik je prave zanezpradneny, neda sa vyhodit.");
				}
			}
			
			break;
		case "kontroler":
			
			System.out.println("Zadaj meno kontrolera");
			command = sc.nextLine();
			
			for(Tester t: testers) {
				if(command.equals(t.getName()) && t.getPersonState() != PersonState.BUSY)
				{
					testers.remove(t);	// vyhodili sme kontrolora
					break;
				}else
				{
					System.out.println("Kontroler je prave zanezpradneny, neda sa vyhodit.");
				}
			}
			break;
		
		case "kontrolerZakazky":
			
			System.out.println("Zadaj meno kontrolera zakazky");
			command = sc.nextLine();
			
			for(OrderController oc: OrderControllers) {
				if(command.equals(oc.getName()))
				{
					OrderControllers.remove(oc);	// vyhodili sme kontrolera zakaziek
					break;
				}else
				{
					System.out.println("Kontroler zakaziek neexistuje.");
				}
			}
			break;
		
		default:
			System.out.println("Zadali ste zle udaje");
		}
			
	}
	
}