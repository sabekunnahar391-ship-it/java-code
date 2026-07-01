public class CarMain {
    public static void main(String[] args) {
     
        Car[] cars = new Car[5];

        for (int i = 0; i < cars.length; i++) {
            String model = "Model " + (i + 1);
			String color = "";

        
            if (i % 2 == 0) {
                color = "Red"; 
            } else {
                color = "Blue";
            }

            int year = 2010 + i;  
            double price = 20000 + (i * 1000); 
            String engineType = "";

          
            if (i % 2 == 0) {
                engineType = "V6";
            } else {
                engineType = "V8"; 
            }
          

            cars[i] = new Car(model, color, year, price, engineType);
        }

        for (int i = 0; i < cars.length; i++) {
            cars[i].displayCarInfo();
        }
    }
}
