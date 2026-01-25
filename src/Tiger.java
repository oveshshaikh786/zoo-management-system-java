<<<<<<< HEAD
import java.io.Serializable;

public class Tiger extends Animal implements Eat, Walk, Serializable {
=======
public class Tiger extends Animal implements Eat, Walk {
>>>>>>> 7e0d1b666eed24092fd2f51972afa024f47f7646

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

<<<<<<< HEAD
    @Override
    public String toString() {
        return "Tiger{" +
                "numberOfStripes=" + numberOfStripes +
                ", speed=" + speed +
                ", soundLevelOfRoar=" + soundLevelOfRoar +
                '}';
    }

=======
>>>>>>> 7e0d1b666eed24092fd2f51972afa024f47f7646
    // Walk interface method
    @Override
    public void walking() {
        System.out.println("Tiger: I am moving at the speed of " + speed + " mph");
    }

<<<<<<< HEAD
    // Eat interface method
    @Override
    public void eatingCompleted() { System.out.println("Tiger: I have eaten meat");
=======
    @Override
    public void eatingFood() {
        System.out.println("Tiger: I have eaten meat");
    }

    // Eat interface method
    @Override
    public void eatingCompleted() {
        //System.out.println("Tiger: I have eaten meat");
>>>>>>> 7e0d1b666eed24092fd2f51972afa024f47f7646
    }


}
