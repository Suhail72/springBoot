package in.depend.beans;

public class DieselEngine implements IEngine {
	
	public DieselEngine() {
		System.out.println("Diesel engine constructor called");
	}

	@Override
	public int start() {
		System.out.println("DieselEngine started");
		return 1;
		
	}

}
