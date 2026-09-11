package opps.classAndObject;

public class Car {
    String model;
    String colour;

    Car(String model, String colour){
        this.model = model;
        this.colour = colour;

    }
    void drive(){
        System.out.println("You drive the "+colour+" "+model);
    }
}
