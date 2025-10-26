package warehouse;

public class Warehouse {
	private static Warehouse instance = null;
	private int plasticParts = 40;
	private int chestParts = 20;
	private int mechanicFlowMeter = 20;
	private int digitalFlowMeter = 20;
	
	private Warehouse() {
		
	}
	
	public static Warehouse getInstance() {
		if(instance == null)
		{
			instance = new Warehouse();
		}
		
		return instance;
	}

	public int getPlasticParts() {
		return plasticParts;
	}

	public void addPlasticParts(int plasticParts) {
		this.plasticParts += plasticParts;
	}
	
	public void takePlasticParts(int plasticParts) {
		this.plasticParts -= plasticParts;
	}

	public int getChestParts() {
		return chestParts;
	}

	public void addChestParts(int chestParts) {
		this.chestParts += chestParts;
	}
	
	public void takeChestParts(int chestParts) {
		this.chestParts -= chestParts;
	}

	public int getMechanicFlowMeter() {
		return mechanicFlowMeter;
	}

	public void addMechanicFlowMeter(int mechanicFlowMeter) {
		this.mechanicFlowMeter += mechanicFlowMeter;
	}
	
	public void takeMechanicFlowMeter(int mechanicFlowMeter) {
		this.mechanicFlowMeter -= mechanicFlowMeter;
	}

	public int getDigitalFlowMeter() {
		return digitalFlowMeter;
	}

	public void addDigitalFlowMeter(int digitalFlowMeter) {
		this.digitalFlowMeter += digitalFlowMeter;
	}
	
	public void takeDigitalFlowMeter(int digitalFlowMeter) {
		this.digitalFlowMeter -= digitalFlowMeter;
	}
	
}
