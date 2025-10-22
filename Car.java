public class Car {
	
	private int id;
	private String brand;
	private String model;
	private int year;
	private String color;
	private int price;
	private int regnum;

	public Car(int id, String brand, String model, int year, String color, int price, int regnum) {
		
		this.id = id;
		this.brand = brand;
		this.model = model;
		this.year = year;
		this.color = color;
		this.price = price;
		this.regnum = regnum;
	}

//Id
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
//Brand
        public String getBrand() {
                return brand;
        }
        public void setBrand(String brand) {
                this.brand = brand;
        }
//Model	
	public String getModel() {
                return model;
        }

        public void setModel(String model) {
                this.model = model;
        }
//Year
        public int getYear() {
                return year;
        }

        public void setYear(int year) {
                this.year = year;
        }
//Price
        public int getPrice() {
                return price;
        }

        public void setPrice(int Price) {
                this.price = price;
	}
//Regnum
        public int getRegnum() {
                return regnum;
        }

        public void setRegnum(int regnum) {
                this.regnum = regnum;
        }
//Color
        public String getColor() {
                return color;
        }

        public void setColor(String color) {
                this.color = color;
        }
}
