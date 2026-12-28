package dependencyinjection;

public class Car {
	private final IEngine engine;
	public Car(IEngine en)
	{
		this.engine = en;
	}
	void drive()
	{
		engine.start();
		System.out.println("Driving the car!!!");
	}
}
