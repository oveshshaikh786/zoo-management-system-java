import java.io.Serializable;

public class Dolphin extends Animal implements Swim, Serializable {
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
    public String toString() {
        return "Dolphin{" +
                "name=" + getNameOfAnimal() +
                ", age=" + getAge() +
                ", height=" + getHeight() +
                ", weight=" + getWeight() +
                ", color='" + colorOfDolphin + '\'' +
                ", swimmingSpeed=" + swimmingSpeed +
                '}';
    }

    @Override
    public void swimming() {
        System.out.println("Dolphin: I am swimming at the speed " + swimmingSpeed + " nautical miles per hour");
    }

    @Override
    public void eatingFood() {
        System.out.println("Dolphin: I am eating delicious fish");
    }

    @Override
    public void eatingCompleted() {
        System.out.println("I have eaten fish");
    }
}
