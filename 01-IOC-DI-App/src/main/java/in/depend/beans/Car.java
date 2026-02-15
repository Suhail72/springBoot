package in.depend.beans;

public class Car {

	private IEngine eng;
	
	public Car() {
		System.out.println("car constructor called");
	}
	
	public void setEng(IEngine eng) {
		System.out.println("set method called");
		this.eng = eng;
	}
	
	public void drive() {
		int status = eng.start();
		if(status >= 1) {
			System.out.println("journey started");
		}else {
			System.out.println("engine trouble");
		}
	}
}
