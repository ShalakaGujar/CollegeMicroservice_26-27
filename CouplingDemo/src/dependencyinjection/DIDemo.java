package dependencyinjection;

public class DIDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IEngine myengine = new HybridEngine();
		Car c = new Car(myengine);
		c.drive();
	}

}
