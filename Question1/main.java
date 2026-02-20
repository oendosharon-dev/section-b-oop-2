//Base class
public class Vehicle {

   //Fields to store vehicle details
   String brand;
   String model;
   int year;
  //Constructor to initialize fields
  public Vehicle(String brand, string model, int year) {
    this.brand = brand;
    this.model = model;
    this.year = year;
  }
  //Method to display vehicle details
  piblic void displayDetails() {
    System.out.println("Vehicle Details:");
    System.out.println("Brand: " + brand);
    System.out.println("Year: "+ year);
  }
}  
    
