import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // for getting input
        Scanner keyboard = new Scanner(System.in);

        // for loop continuation - 1 represents true
        int continueOuterLoop = 1;
        int continueInnerLoop = 1;

        // for menu choice
        int menuChoice = 1;

        Tiger tigerObject = new Tiger();
        Dolphin dolphinObject = new Dolphin();
        Penguin penguinObject = new Penguin();

        do {
            switch (animalChoiceMenu(keyboard)) {

                case 1: // Tiger
                    do {
                        System.out.println("The animal which is chosen is: " + tigerObject.getNameOfAnimal());
                        menuChoice = animalDetailsManipulationMenu(keyboard, tigerObject);

                        switch (menuChoice) {
                            case 1:
                                System.out.println("Enter Age:");
                                tigerObject.setAge(keyboard.nextInt());
                                System.out.println("Enter Height");
                                tigerObject.setHeight(keyboard.nextInt());
                                System.out.println("Enter Weight:");
                                tigerObject.setWeight(keyboard.nextInt());
                                System.out.println("Enter number of stripes:");
                                tigerObject.setNumberOfStripes(keyboard.nextInt());
                                System.out.println("Enter speed:");
                                tigerObject.setSpeed(keyboard.nextInt());
                                System.out.println("Enter sound level of roar:");
                                tigerObject.setSoundLevelOfRoar(keyboard.nextInt());
                                break;

                            case 2:
                                System.out.println("----------------------------");
                                System.out.println("Age: " + tigerObject.getAge());
                                System.out.println("Height: " + tigerObject.getHeight());
                                System.out.println("Weight: " + tigerObject.getWeight());
                                System.out.println("Number of Stripes: " + tigerObject.getNumberOfStripes());
                                System.out.println("Speed: " + tigerObject.getSpeed());
                                System.out.println("Sound level of Roar: " + tigerObject.getSoundLevelOfRoar());
                                System.out.println("----------------------------");
                                break;

                            case 3:
                                tigerObject.walking();
                                break;

                            case 4:
                                tigerObject.eatingFood();
                                tigerObject.eatingCompleted();
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }
                        System.out.println("Continue with this animal ? (Enter 1 for yes/ 2 for no):");
                        continueInnerLoop = keyboard.nextInt();
                    } while (continueInnerLoop == 1);
                    break;

                case 2: // Dolphin
                    do {
                        System.out.println("The animal which is chosen is : " + dolphinObject.getNameOfAnimal());
                        menuChoice = animalDetailsManipulationMenu(keyboard, dolphinObject);
                        // get menu choice
                        switch (menuChoice) {
                            case 1:
                                System.out.println("Enter Age:");
                                dolphinObject.setAge(keyboard.nextInt());
                                System.out.println("Enter Height");
                                dolphinObject.setHeight(keyboard.nextInt());
                                System.out.println("Enter Weight:");
                                dolphinObject.setWeight(keyboard.nextInt());
                                System.out.println("Enter color of dolphin:");
                                keyboard.nextLine();
                                dolphinObject.setColorOfDolphin(keyboard.nextLine());
                                System.out.println("Enter swimming speed:");
                                dolphinObject.setSwimmingSpeed(keyboard.nextInt());
                                break;

                            case 2:
                                System.out.println("-------------------------------");
                                System.out.println("Age: " + dolphinObject.getAge());
                                System.out.println("Height: " + dolphinObject.getHeight());
                                System.out.println("Weight: " + dolphinObject.getWeight());
                                System.out.println("Color: " + dolphinObject.getColorOfDolphin());
                                System.out.println("Swimming Speed: " + dolphinObject.getSwimmingSpeed());
                                System.out.println("-------------------------------");
                                break;

                            case 3:
                                dolphinObject.swimming();
                                break;

                            case 4:
                                dolphinObject.eatingFood();
                                dolphinObject.eatingCompleted();
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }
                        System.out.println("Continue with this animal ? (Enter 1 for yes/ 2 for no):");
                        continueInnerLoop = keyboard.nextInt();
                    } while (continueInnerLoop == 1);
                    break;

                case 3: // Penguin
                    do {
                        System.out.println("The animal which is chosen is: " + penguinObject.getNameOfAnimal());
                        menuChoice = animalDetailsManipulationMenu(keyboard, penguinObject);

                        switch (menuChoice) {
                            case 1:
                                System.out.println("Enter Age");
                                penguinObject.setAge(keyboard.nextInt());

                                System.out.println("Enter Height");
                                penguinObject.setHeight(keyboard.nextInt());

                                System.out.println("Enter Weight");
                                penguinObject.setWeight(keyboard.nextInt());

                                System.out.println("Is the penguin swimming? (true/false):");
                                penguinObject.setIsSwimming(keyboard.nextBoolean());

                                System.out.println("Enter the walk speed of the penguin:");
                                penguinObject.setWalkSpeed(keyboard.nextDouble());

                                System.out.println("Enter the swim speed of the penguin:");
                                penguinObject.setSwimSpeed(keyboard.nextDouble());
                                break;

                            case 2:
                                penguinObject.displayCharacteristics();
                                break;

                            case 3:
                                if (penguinObject.getIsSwimming()) {
                                    penguinObject.swimming();
                                } else {
                                    penguinObject.walking();
                                }
                                break;

                            case 4:
                                penguinObject.eatingFood();
                                penguinObject.eatingCompleted();
                                break;

                            default:
                                System.out.println("Invalid choice");

                        }
                        System.out.println("Continue with this animal ? (Enter 1 for yes/ 2 for no): ");
                        continueInnerLoop = keyboard.nextInt();
                    } while (continueInnerLoop == 1);
                    break;

                case 4:
                    System.out.println("Write the objects to file.");
                    writeObjectsToFile(tigerObject, penguinObject, dolphinObject);
                    break;

                case 5:
                    System.out.println("File read successfully.");
                    readObjectsFromFile();
                    break;

                default:
                    System.out.println("Sorry no such animal available.");
            }
            System.out.println("------ Zoo Management System ------");
            System.out.println("Continue main menu? (Enter 1 for yes/ 2 for no):");
            continueOuterLoop = keyboard.nextInt();
        } while (continueOuterLoop == 1);
    }

    private static int animalChoiceMenu(Scanner keyboard) {
        int choiceGivenByUser;

        System.out.println("******* ZOO ANIMAL choice menu ******");
        System.out.println("1. Tiger");
        System.out.println("2. Dolphin");
        System.out.println("3. Penguin");
        System.out.println("4. Save animals to file");
        System.out.println("5. Display saved animals from file");
        System.out.println("Enter choice of animal (1-5):");
        choiceGivenByUser = keyboard.nextInt();
        return choiceGivenByUser;
    }

    private static int animalDetailsManipulationMenu(Scanner keyboard, Animal animal) {
        int choiceGivenByUser;

        System.out.println("******* ANIMAL details menu for: " + animal.getNameOfAnimal() + " ******");
        System.out.println("1. Set properties");
        System.out.println("2. Display properties");
        System.out.println("3. Display movement");
        System.out.println("4. Display eating");
        System.out.println("Enter choice (1-4):");
        choiceGivenByUser = keyboard.nextInt();
        return choiceGivenByUser;
    }

    public static void writeObjectsToFile (Tiger tiger, Penguin penguin, Dolphin dolphin) {

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("tiger.txt"))){
            oos.writeObject(tiger);
            System.out.println("Tiger State Saved Successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("penguin.txt"))){
            oos.writeObject(penguin);
            System.out.println("Penguin State Saved Successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("dolphin.txt"))){
            oos.writeObject(dolphin);
            System.out.println("Dolphin State Saved Successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void readObjectsFromFile () {

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("tiger.txt"))){
            Tiger tiger = (Tiger) ois.readObject();
            System.out.println("Tiger data retrieved from file: " + tiger.toString());
        } catch (IOException  | ClassNotFoundException e) {
            e.printStackTrace();
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("penguin.txt"))) {
            Penguin penguin = (Penguin) ois.readObject();
            System.out.println("Penguin data retrieved from file: " + penguin.toString());
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("dolphin.txt"))) {
            Dolphin dolphin = (Dolphin) ois.readObject();
            System.out.println("Dolphin data retrieved from file: " + dolphin.toString());
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}



