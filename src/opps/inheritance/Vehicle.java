package opps.inheritance;

public class Vehicle {
    private String model;
    private int speed;
    private int price;
//    Getter
    public String getModel(){
        return model;
    }
    public int getSpeed(){
        return speed;
    }
    public int getPrice(){
        return price;
    }
//    Setter
    public void setModel(String model){
        this.model = model;
    }
    public void setSpeed(int speed){
        this.speed = speed;
    }
    public void setPrice(int price){
        this.price = price;
    }

//    Constructor
   public Vehicle(String model, int speed, int price){
        this.model = model;
        this.speed = speed;
        this.price = price;

    }
}
