<<<<<<< HEAD
import java.io.Serializable;

public class Penguin extends Animal implements Walk, Swim, Eat, Serializable {
=======
public class Penguin extends Animal implements Walk, Swim, Eat {
>>>>>>> 7e0d1b666eed24092fd2f51972afa024f47f7646
    private boolean isSwimming;
    private double walkSpeed;
    private double swimSpeed;

    public Penguin(){
        super("Penguin");
        this.isSwimming = false;
        this.walkSpeed = 2.0;
        this.swimSpeed = 5.0;
    }

    public boolean getIsSwimming(){
        return isSwimming;
    }

    public void setIsSwimming(boolean isSwimming) {
        this.isSwimming = isSwimming;
    }

    public double getWalkSpeed(){
        return  walkSpeed;
    }

    public void setWalkSpeed(double walkSpeed){
        this.walkSpeed = walkSpeed;
    }

    public double getSwimSpeed() {
        return swimSpeed;
    }

    public void setSwimSpeed(double swimSpeed) {
        this.swimSpeed = swimSpeed;
    }

    @Override
    public void eatingFood() {
        System.out.println(getNameOfAnimal() + " is pecking and eating fish.");
    }

    @Override
    public void eatingCompleted() {
        System.out.println(getNameOfAnimal() + " has finished eating the fish!");
    }

    @Override
<<<<<<< HEAD
    public String toString() {
        return "Penguin{" +
                "isSwimming=" + isSwimming +
                ", walkSpeed=" + walkSpeed +
                ", swimSpeed=" + swimSpeed +
                '}';
    }

    @Override
=======
>>>>>>> 7e0d1b666eed24092fd2f51972afa024f47f7646
    public void walking() {
        if(!isSwimming){
            System.out.println(getNameOfAnimal() + " is walking at speed " + walkSpeed + "km/h.");
        } else {
            System.out.println(getNameOfAnimal() + "cannot walk while swimming!");
        }
    }

    @Override
    public void swimming() {
        if(isSwimming){
            System.out.println(getNameOfAnimal() + " is swimming at speed " + swimSpeed + "km/h.");
        } else {
            System.out.println(getNameOfAnimal() + " is not swimming right now!");
        }
    }

    public void displayCharacteristics(){
        System.out.println("\n" +
                "---- Penguin Characteristics ----");
        System.out.println("Age: " + getAge());
        System.out.println("Height: " + getHeight());
        System.out.println("Weight: " + getWeight());
        System.out.println("Walking Speed: " + getWalkSpeed());
        System.out.println("Swimming Speed: " + getSwimSpeed());
        System.out.println("Current State: " + (getIsSwimming() ? "Swimming" : "Walking"));
        System.out.println("---------------------------------");
    }
}
