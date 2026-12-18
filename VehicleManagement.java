package Inheritance.Java;
class vehicle{
	String make;
	String model;
	int year;
	vehicle(String make,String model,int year){
		this.make=make;
		this.model=model;
		this.year=year;
	}
	void displayInfo() {
		System.out.println(make+" "+model+" "+year);
	}
}
class Car extends vehicle{
	int numberOfDoors;
	Car(String make, String model, int year, int numberOfDoors ){
		super(make,model,year);
		this.numberOfDoors=numberOfDoors;
	}
	void displaycarInfo() {
		System.out.println("number of doors:"+numberOfDoors);
	}
}
class Truck extends vehicle{
	int cargoCapacity;
		Truck(String make, String model, int year, int cargoCapacity){
			super(make,model,year);
			this.cargoCapacity=cargoCapacity;
		}
		void displayTruckInfo() {
			System.out.println("CargoCapacity :"+cargoCapacity+"kg");
		}
	}
class Motorcycle extends vehicle{
	boolean hasSidecar;
		Motorcycle(String make, String model, int year, boolean hasSidecar){
			super(make,model,year);
			this.hasSidecar=hasSidecar;
		}
		void displayMotorcycleInfo() {
			System.out.println("Has Sidecar:"+hasSidecar);
		}
	}

public class VehicleManagement {

	public static void main(String[] args) {
		vehicle car = new Car("Toyota", "Corolla", 2022, 4);
		car.displayInfo();
		((Car) car).displaycarInfo();
		System.out.println();
		vehicle truck = new Truck("Ford", "F-150", 2021, 1000);
		truck.displayInfo(); 
		((Truck) truck).displayTruckInfo();
		System.out.println();
		vehicle motorcycle = new Motorcycle("Harley-Davidson", "Street Glide", 2023, true); 
		motorcycle.displayInfo(); 
		((Motorcycle) motorcycle).displayMotorcycleInfo();
		
	}

}
