package zamestnanci;

public class OrderController extends Person implements Iwork {

	public OrderController(String pName, String pPw) {
		super(pName, pPw);
		addCommand("work");
	}

}
