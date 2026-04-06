package program;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car{
	
	private String carId;
	private String brand;
	private String model;
	private boolean isAvailable;
	private double basePricePerDay;
	
	public Car(String carId, String brand, String model, double basePricePerDay) {
		this.carId = carId;
		this.model = model;
		this.brand = brand;
		this.basePricePerDay = basePricePerDay;
		this.isAvailable = true;
	}
	
	public double calculateTotalPrice(int rentalDays) {
		return  basePricePerDay * rentalDays;
	}

	public String getCarId() {
		return carId;
	}

	public void setCarId(String carId) {
		this.carId = carId;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public double getBasePricePerDay() {
		return basePricePerDay;
	}

	public void setBasePricePerDay(double basePricePerDay) {
		this.basePricePerDay = basePricePerDay;
	}
	
	public boolean isAvailable() {
		return isAvailable;
	}
	
	public void rent() {
		isAvailable = false;
	}
	public void returnCar () {
		  isAvailable = true;
	}
}

class Customer{
	private String name;
	private String id;
	
	public Customer(String id, String name) {

		this.name = name;
		this.id = id;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

}

class Rental{
	private Car car;
	private Customer customer;
	private int days;
	
	public Rental(Car car, Customer customer, int days) {
	
		this.car = car;
		this.customer = customer;
		this.days = days;
	}

	public Car getCar() {
		return car;
	}

	public void setCar(Car car) {
		this.car = car;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}
	
}

 class RentalCars{
	private List<Car> cars;
	private List<Customer> customers;
	private List<Rental> rentals;
	
	 public RentalCars(){
		 cars = new ArrayList<>();
		 customers = new ArrayList<>();
		 rentals = new ArrayList<>();
	 }
	 
	 public void addCar(Car car) {
		 cars.add(car);
	 }
	 public void addCustomer(Customer customer) {
		 customers.add(customer);
	 }
	 public void rentMyCar(Car car, Customer customer, int days) {
		 if(car.isAvailable()) {
			 car.rent();
			 rentals.add(new Rental(car,customer,days));
		 } else {
			 System.out.println("Car not Available for Rent.");
		 }
	 }
	 public void returnMyCar(Car car) {
         Rental rentalToRemove = null;
		 for(Rental rental : rentals) {
			 if(rental.getCar().equals(car)) {
				 rentalToRemove = rental;
				 break;
			 }
		}
		 if(rentalToRemove !=null) {
			 rentals.remove(rentalToRemove);
			 car.returnCar();
		 }else {
			 System.out.println("Car was not rented");
		 }
	 }
	 public void menu() {
		 Scanner sc = new Scanner(System.in);
		 while(true) {
			
			    System.out.println("===== Car Rental System =====");
	            System.out.println("1. Rent a Car");
	            System.out.println("2. Return a Car");
	            System.out.println("3. Exit");
	            System.out.print("Enter your choice: ");
	            
	            int choice = sc.nextInt();
	            sc.nextLine(); 
	            
	            if(choice == 1) {
	                System.out.println("\n== Rent a Car ==\n");
	                System.out.print("Enter your name: ");
	                String custName = sc.nextLine();
	                System.out.println("\nAvailable Cars:");
	                for (Car car : cars) {
	                	if(car.isAvailable()) {
	                		System.out.println(car.getCarId() + "-" + car.getModel() + "-"+ car.getBrand());
	                	}
	                }
	                System.out.println("\n Enter the Car Id you want to rent :");
	                String carId = sc.nextLine();
	                
	               System.out.println("Enter no. of days you want to rent the car :");
	               int rentalDays = sc.nextInt();
	               sc.nextLine();
	               
	               Customer newCustomer = new Customer("CUS" + (customers.size()+1), custName);
	               addCustomer(newCustomer);
	               
	               Car selectedCar = null;
	               for (Car car : cars) {
	            	   if(car.getCarId().equals(carId) && car.isAvailable()) {
	            		   selectedCar = car;
	            		   break;
	            	   }
	               }
	               
	               if(selectedCar != null) {
	            	   double totalAmount = selectedCar.calculateTotalPrice(rentalDays);
	            	   System.out.println("\n== Rental Information ==\n");
	            	   System.out.println("Customer Name :" + newCustomer.getName());
	            	   System.out.println("Customer ID :" + newCustomer.getId());
	            	   System.out.println("Car :" + selectedCar.getCarId() + selectedCar.getBrand() + selectedCar.getModel());
	            	   System.out.println("Rental Days :" + rentalDays);
	            	   System.out.println("Total Amount : " + totalAmount);
	            	   
	            	   System.out.println("Are You sure you want to continue : (Y/N)");
	            	   String confirm = sc.nextLine();
	            	   
	            	   if(confirm.equalsIgnoreCase("Y")) {
	            		   rentMyCar(selectedCar, newCustomer , rentalDays);
	            		   System.out.println("\nCar rented successfully.");
	            	   }else {
	            		   System.out.println("\nRental Cancelled");
	            	   }
	               }else {
	            	   System.out.println("\nInvalid Id, please select correct Id");
	               }
	            } 
	            
	            else if(choice ==2) {
	                System.out.println("\n== Return a Car ==\n");
	                System.out.println("Ener Car ID you want to return :");
	                String carId = sc.nextLine();
	                
	                Car returnThisCar = null;
	                for(Car car : cars) {
	                	if(car.getCarId().equals(carId) && !car.isAvailable()) {
	                		returnThisCar = car;
	                		break;
	                	}
	                }
	                
	                if(returnThisCar != null) {
	                	Customer testCust = null;
	                	for (Rental rental : rentals) {
	                		if(rental.getCar() == returnThisCar) {
	                			testCust = rental.getCustomer();
	                			break;
	                		}
	                	}
	                	
	                	if(testCust != null) {
	                		returnMyCar(returnThisCar);
	                		System.out.println(" Car Returned Successfully by : "+ testCust.getName());
	                	} else {
	                		System.out.println("Return unsuccessfull some info missing");
	                	}
	                } else {
	                	System.out.println("Return unsuccessfull wrong Car ID");
	                }
	            }
	            
	            else if(choice == 3) {
	            	break;
	            } else {
	            	System.out.println("Invalid choice. Please enter a valid option.");
	            }
		 }
		 
		 System.out.println("\nThank you for using the Car Rental System!");
	 }
}
 

 
public class MainCar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RentalCars rentalCars = new RentalCars();
		Car car1 = new Car("C001", "Toyota", "Camry", 60.0);
		Car car2 = new Car("C002", "Honda", "Accord", 70.0);
	    Car car3 = new Car("C003", "Mahindra", "Thar", 150.0);
	    
	    rentalCars.addCar(car1);
	    rentalCars.addCar(car2);
	    rentalCars.addCar(car3);
	    
	    rentalCars.menu();
	}

}