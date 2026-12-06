package com.car_rental_system.module;
import java.util.*;

public class CarRentalSystem {

	private List<Car> cars;
	private List<Customer> customers;
	private List<Rental> rentals;

	public  CarRentalSystem() {

		cars=new ArrayList<>();
		customers =new ArrayList<>();
		rentals=new ArrayList<>();
	}

	public void addCar(Car car) {

		cars.add(car);

	}


	public void addCustomer(Customer customer) {

		customers.add(customer);

	}

	public void rentCar(Car car ,Customer customer ,int days) {

		if(car.isAvailable()) {

			car.rent();
			rentals.add(new Rental(car,customer,days));
		}
		else {
			System.out.println("Car Is Not Available For A Rent ");
		}
	}

	public void returncar(Car car) {

		car.returnCar();

		Rental rentalToRemove=null;

		for(Rental rental :rentals) {

			if(rental.getCar()==car) {
				rentalToRemove=rental;
				break;
			}
		}

		if(rentalToRemove != null) {

			rentals.remove(rentalToRemove);

			System.out.println("Car Successfully returned");

		}else{
			System.out.println("Car was not rented ");
		}


	}
	public void menu() {


		Scanner sc=new Scanner(System.in);

		while(true) {

			System.out.println("=====  Car Rental System =====");
			System.out.println("1: Rent a car ");
			System.out.println("2 : Return a car ");
			System.out.println("3 :  Exit ");


			System.out.println(" Enter  your Choice :");
			int choice =sc.nextInt();

			sc.nextLine();//consume the new line 

			if(choice==1) {

				System.out.println("\n === Rent a Car ====\n");
				System.out.println(" Enter your Name  ");
				String customerName =sc.nextLine();

				System.out.println("=== Available Cars ===");

				for(Car car:cars) {

					if(car.isAvailable()) {

						System.out.println(car.getCarId()+" - "+car.getBrand()+" - "+car.getModel());
					}

				}
				System.out.println("\n Enter the  car id yu want to rent :");
				String carId=sc.nextLine();

				System.out.println("Enter the number of days for rental :");
				int rentalDays=sc.nextInt();
				sc.nextLine();

				Customer newCustomer=new Customer("CUS"+(customers.size()+1),customerName);
				addCustomer(newCustomer);

				Car selectedCar=null;

				for(Car car:cars) {

					if(car.getCarId().equals(carId) && car.isAvailable()) {
						selectedCar=car;
						break;
					}
				}

				if(selectedCar != null) {

					double totalPrice=selectedCar.calculatePrice(rentalDays);
					System.out.println("\n  rental information  \n");
					System.out.println("Customer Id :"+newCustomer.getCustomerId());
					System.out.println("Custome name :"+newCustomer.getName());

					System.out.println("Car :"+selectedCar.getBrand()+"    "+selectedCar.getModel());
					System.out.println("Rental Days :"+ rentalDays);
					System.out.println("Total Price :$%2fn"+totalPrice);


					System.out.println("\n confirm  rental (Y|N):");
					String confirm=sc.nextLine();

					if(confirm.equalsIgnoreCase("Y")) {
						rentCar(selectedCar,newCustomer,rentalDays);
						System.out.println("\n car rented successfully ");


					}else {
						System.out.println("\n Rental Canceled ");
					}
				}
				else {

					System.out.println("\n invalid car selection or car not available for the rent ");

				}

			}
			else if(choice == 2 ) {
				
				System.out.println("\n Return a Car \n");
				
				System.out.println("Enter the car id you want to return :");
				String carId=sc.nextLine();
				
				
				Car carToReturn=null;
				
				for(Car car:cars) {
					if(car.getCarId().equals(carId) && !car.isAvailable()) {
						
						carToReturn=car;
						break;
					}
				}
				if(carToReturn  != null) {
					
					Customer customer=null;
				    for(Rental rental:rentals) {
				    	
				    	if(rental.getCar()==carToReturn) {
				    		customer=rental.getCustomer();
				    		break;
				    	}
				    }
				    if(customer != null) {
				    	returncar(carToReturn);
				    	
				    	System.out.println("Car return successfully by "+customer.getName());
				    }
					
				    
				    else {
				    	System.out.println("Car was not rented or rental information is Missing ");
				    }
				}
				else {
					System.out.println("Invalid Car Id or car is not rented ");
				}
				
			}else if(choice==3) {
				break;
			}else {
				System.out.println("Invalid Choice ,please enter the valid option ");
			}

		}
		
		System.out.println("\n thank you for using the car rental syatem ");
	}
}


