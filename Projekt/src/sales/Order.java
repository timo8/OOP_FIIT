package sales;

import java.io.Serializable;
import java.util.Random;


public class Order implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private int smartGmetersCount;
	private int mechanicGmetersCount;
	private int orderState;
	private int orderID = 0;

	
	
	public int getSmartCount() {
		return this.smartGmetersCount;
	}
	
	public int getMechanicCount() {
		return this.mechanicGmetersCount;
	}
	
	/**
	 * Vytvorenie zákazky
	 * @param sCount
	 * @param mCount
	 */
	public Order(int sCount, int mCount) {
		Random rand = new Random();
		
		this.smartGmetersCount = sCount;
		this.mechanicGmetersCount = mCount;

		this.orderID = sCount + mCount + rand.nextInt(100);	// priradenie ID k zakazke
		
	}
	
	
	public int getOrderState() {
		return orderState;
	}

	public void setOrderState(int orderState) {
		this.orderState = orderState;
	}

	public int getOrderID() {
		return orderID;
	}
	
	
	
}
