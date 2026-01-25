<<<<<<< HEAD
import java.io.Serializable;

public class Dolphin extends Animal implements Swim, Serializable {
=======
public class Dolphin extends Animal implements Swim {
>>>>>>> 7e0d1b666eed24092fd2f51972afa024f47f7646

    private String colorOfDolphin;
    private int swimmingSpeed;

    public Dolphin() {
        super("Dolphin");
    }

    public void setColorOfDolphin(String colorOfDolphin) {
        this.colorOfDolphin = colorOfDolphin;
    }

    public String getColorOfDolphin() {
        return colorOfDolphin;
    }

    public void setSwimmingSpeed(int swimmingSpeed) {
        this.swimmingSpeed = swimmingSpeed;
    }

    public int getSwimmingSpeed() {
        return swimmingSpeed;
    }

    @Override
<<<<<<< HEAD
    public String toString() {
        return "Dolphin{" +
                "colorOfDolphin='" + colorOfDolphin + '\'' +
                ", swimmingSpeed=" + swimmingSpeed +
                '}';
    }

    @Override
=======
>>>>>>> 7e0d1b666eed24092fd2f51972afa024f47f7646
    public void swimming() {
        System.out.println("Dolphin: I am swimming at the speed " + swimmingSpeed + " nautical miles per hour");
    }

    @Override
    public void eatingFood() {
        System.out.println("Dolphin: I am eating delicious fish and I have eaten fish");
    }

    @Override
    public void eatingCompleted() {
        //System.out.println(" I have eaten fish");
    }
<<<<<<< HEAD
=======

>>>>>>> 7e0d1b666eed24092fd2f51972afa024f47f7646
}
