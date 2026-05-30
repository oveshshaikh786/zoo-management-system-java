import java.io.Serializable;

public class Tiger extends Animal implements Walk, Serializable {

    private int numberOfStripes;
    private int speed;
    private int soundLevelOfRoar;

    public Tiger(){
        super("Tiger");
    }

    public void setNumberOfStripes(int numberOfStripes) {
        this.numberOfStripes = numberOfStripes;
    }

    public int getNumberOfStripes() {
        return numberOfStripes;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSoundLevelOfRoar(int soundLevelOfRoar) {
        this.soundLevelOfRoar = soundLevelOfRoar;
    }

    public int getSoundLevelOfRoar() {
        return soundLevelOfRoar;
    }

    @Override
    public String toString() {
        return "Tiger{" +
                "name=" + getNameOfAnimal() +
                ", age=" + getAge() +
                ", height=" + getHeight() +
                ", weight=" + getWeight() +
                ", numberOfStripes=" + numberOfStripes +
                ", speed=" + speed +
                ", soundLevel=" + soundLevelOfRoar +
                '}';
    }

    @Override
    public void eatingCompleted() {
        System.out.println("Tiger: I have eaten meat.");
    }

    @Override
    public void walking() {
        System.out.println("Tiger: I am moving at the speed " + speed);
    }

}
