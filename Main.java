public class Main {
	
	public static Car[] getCarByBrend(Car[] cars, String brend) {
		int count = 0;
		for (Car car : cars) {
			if (car.getBrand() == brend) {
				count++;
			}
		}

		Car[] sortCars = new Car[count];
		int index = 0;

		for (Car car : cars) {
			if (car.getBrand() == brend) {
				sortCars[index] = car;
				index++;
			}
		}
		return sortCars;	
	}
	
	public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
		int count = 0;
		for (Car car : cars) {
			if (car.getBrand() == brend && 2025 - car.getYear() > years) {
				count++;
			}
		}

		Car[] sortCars = new Car[count];
		int index = 0;

		for (Car car : cars) {
			if (car.getBrand() == brend && 2025 - car.getYear() > years) {
                                sortCars[index] = car;
				index++;
			}
		}
		return sortCars;
	}

		

	public static void main(String[] args) {
        	Car[] cars = {
            		new Car(1, "Toyota", "Camry", 2020, "Black", 25000, 12345),
            		new Car(2, "BMW", "X5", 2021, "White", 60000, 12346),
            		new Car(3, "Toyota", "Corolla", 2019, "Red", 20000, 12347),
            		new Car(4, "Mercedes", "C-Class", 2022, "Silver", 45000, 12348),
            		new Car(5, "Toyota", "RAV4", 2021, "Blue", 30000, 12349)
		};

		Car[] toyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 4);
		
		
		for (Car car : toyotaCars) {
			System.out.println("ID: " + car.getId());
			System.out.println("BREND: " + car.getBrand());
			System.out.println("MODEL: " + car.getModel());
			System.out.println("YEAR: " + car.getYear());
			System.out.println("COLOR: " + car.getColor());
			System.out.println("PRICE: " + car.getPrice());
			System.out.println("REG NUM: " + car.getRegnum());
		}

        
	}
}

