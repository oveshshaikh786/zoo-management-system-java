import java.io.Serializable;

public class Tiger extends Animal implements Eat, Walk, Serializable {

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
                "numberOfStripes=" + numberOfStripes +
                ", speed=" + speed +
                ", soundLevelOfRoar=" + soundLevelOfRoar +
                '}';
    }

    // Walk interface method
    @Override
    public void walking() {
        System.out.println("Tiger: I am moving at the speed of " + speed + " mph");
    }

    // Eat interface method
    @Override
    public void eatingCompleted() { System.out.println("Tiger: I have eaten meat");
    }


}
