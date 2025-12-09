package vehical;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Bike {
	private String bikeid;
	private String brand;
	private String model;
	private double basePricePerday;
	private boolean isavailabel;

	public Bike(String bikeid, String brand, String model, double basePricePerday) {
		this.bikeid = bikeid;
		this.brand = brand;
		this.model = model;
		this.basePricePerday = basePricePerday;
		this.isavailabel = true;
	}

	public String getbikeid() {
		return bikeid;
	}

	public String getbrand() {
		return brand;
	}

	public String getmodel() {
		return model;
	}

	public double getbasepriceperday(int rentaldays) {
		return basePricePerday * rentaldays;
	}

	public boolean getisavailabel() {
		return isavailabel;
	}

	public void rent() {
		isavailabel = false;
	}

	public void returnbike() {
		isavailabel = true;
	}
}

class Customer {
	private String customerid;
	private String customername;

	public Customer(String customerid, String customername) {
		this.customerid = customerid;
		this.customername = customername;
	}

	public String getcustomerid() {
		return customerid;
	}

	public String getcustomername() {
		return customername;
	}
}

class Rental {
	private Bike bike;
	private Customer customer;
	private int days;

	public Rental(Bike bike, Customer customer, int days) {
		this.bike = bike;
		this.customer = customer;
		this.days = days;
	}

	public Bike getbike() {
		return bike;
	}

	public Customer getcustomer() {
		return customer;
	}

	public int getdays() {
		return days;
	}
}

class Bikerentalsystem {
	private List<Bike> bikes;
	private List<Customer> customers;
	private List<Rental> rentals;

	public Bikerentalsystem() {
		bikes = new ArrayList<>();
		customers = new ArrayList<>();
		rentals = new ArrayList<>();
	}

	public void addbike(Bike bike) {
		bikes.add(bike);
	}

	public void addcustomer(Customer customer) {
		customers.add(customer);
	}

	public void rentalbike(Bike bike, Customer customer, int days) {
		if (bike.getisavailabel()) {
			bike.rent();
			rentals.add(new Rental(bike, customer, days));
		} else {
			System.out.println("this bike is not availabel");
		}
	}

	public void returnbike(Bike bike) {
		bike.returnbike();
		Rental rentaltoremove = null;
		for (Rental rental : rentals) {
			if (rental.getbike() == bike) {
				rentaltoremove = rental;
				break;
			}
		}
		if (rentaltoremove != null) {
			rentals.remove(rentaltoremove);
			System.out.println("bike return successfully.");
		} else {
			System.out.println("bike was not returned");
		}
	}

	public void menu() {
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("====Bike Rental System====");
			System.out.println("1. Rent a bike");
			System.out.println("2. Return a bike");
			System.out.println("3. Exit");
			System.out.println("Enter your choice");

			int choice = scanner.nextInt();
			scanner.nextLine();

			if (choice == 1) {
				System.out.println("\n== Rent a Bike ==\n");
				System.out.println("Enter your name");
				String customername = scanner.nextLine();

				System.out.println("\n==Available Bike");
				for (Bike bike : bikes) {
					System.out.println();
					if (bike.getisavailabel()) {
						System.out.println(bike.getbikeid() + "-" + bike.getbrand() + "-" + bike.getmodel());
					}
				}

				System.out.println("\nEnter the bike id you want to rent");
				String bikeid = scanner.nextLine();

				System.out.println("Enter the number of days for rental: ");
				int rentaldays = scanner.nextInt();
				scanner.nextLine();

				Customer newCustomer = new Customer("CUS" + (customers.size() + 1), customername);
				addcustomer(newCustomer);

				Bike selectedbike = null;
				for (Bike bike : bikes) {
					if (bike.getbikeid().equals(bikeid) && bike.getisavailabel()) {
						selectedbike = bike;
						break;
					}
				}

				if (selectedbike != null) {
					double totalprice = selectedbike.getbasepriceperday(rentaldays);
					System.out.println("\n== Rental Information ==\n");
					System.out.println("Customer Id: " + newCustomer.getcustomerid());
					System.out.println("Customer Name: " + newCustomer.getcustomername());
					System.out.println("Bike: " + selectedbike.getbrand() + " " + selectedbike.getmodel());
					System.out.println("Rental Days: " + rentaldays);
					System.out.printf("Total Price: $%.2f%n", totalprice);

					System.out.println("\nConfirm rental (Y/N): ");
					String confirm = scanner.nextLine();

					if (confirm.equalsIgnoreCase("Y")) {
						rentalbike(selectedbike, newCustomer, rentaldays);
						System.out.println("\nCar rented succussfully.");
					} else {
						System.out.println("\nRental canceled. ");
					}
				} else {
					System.out.println("invalid Bike selection or Bike not availabe; for rent.");
				}
			} else if (choice == 2) {
				System.out.println("\nReturn a Bike==\n");
				System.out.println("enter a Bike id you want to return: ");
				String bikeid = scanner.nextLine();

				Bike bikeToreturn = null;
				for (Bike bike : bikes) {
					if (bike.getbikeid().equals(bikeid) && !bike.getisavailabel()) {
						bikeToreturn = bike;
						break;
					}
				}

				if (bikeToreturn != null) {
					Customer customer = null;
					for (Rental rental : rentals) {
						if (rental.getbike() == bikeToreturn) {
							customer = rental.getcustomer();
							break;
						}
					}

					if (customer != null) {
						returnbike(bikeToreturn);
						System.out.println("bike returned successfully by " + customer.getcustomername());
					} else {
						System.out.println("bike was not rented or rental information is missing");
					}
				} else {
					System.out.println("Invalid bike id or bike is not returned.");
				}

			} else if (choice == 3) {
				break;
			} else {
				System.out.println("Tnvalid choice please enter a valid option.");
			}

		}
		System.out.println("Thank you for using the Bike rental system");
	}
}

public class Bike_Rental_System {
	public static void main(String[] args) {
		Bikerentalsystem rentalsystem = new Bikerentalsystem();
		Bike bike1 = new Bike("C001", "Royal Enfield", "Hunter 350", 1500);
		Bike bike2 = new Bike("C002", "Yamaha", "R15", 800);
		Bike bike3 = new Bike("C003", "Honda", "Sp", 300);
		rentalsystem.addbike(bike1);
		rentalsystem.addbike(bike2);
		rentalsystem.addbike(bike3);

		rentalsystem.menu();

	}
}

