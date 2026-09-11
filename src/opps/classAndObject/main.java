package opps.classAndObject;

public class main {
    public static void main(String[] args) {
        Car car1 = new Car("Bmw","Red");
        Car car2 = new Car("Mustang","yellow");
        Car car3 = new Car("Charger ","Green");

        Car[] cars = {car1, car2, car3};
        for (Car car : cars){
            car.drive();
        }
        }
    }
