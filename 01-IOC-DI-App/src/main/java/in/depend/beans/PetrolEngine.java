package in.depend.beans;

public class PetrolEngine implements IEngine {
	
	public PetrolEngine() {
		System.out.println("PetrolEngine constructor called");
	}

	@Override
	public int start() {
		System.out.println("PetrolEngine started");
		return 1;
	}
	

}
