package loosecoupling;

public class Car {
	//PetrolEngine engine = new PetrolEngine();
	// HybridEngine engine = new HybridEngine();
	IEngine engine = new HybridEngine();
	//IEngine engine = new PetrolEngine();
	void drive()
	{
		engine.start();
		System.out.println("Driving the car!!!");
	}
}
