package tightcoupling;

public class Car {
	//PetrolEngine engine = new PetrolEngine();
	HybridEngine engine = new HybridEngine();
	void drive()
	{
		engine.start();
		System.out.println("Driving the car!!!");
	}
}
