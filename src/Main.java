// Client code to test the Bridge pattern
public class Main {
    public static void main(String[] args) {
        // A Warrior controlled by keyboard
        GameCharacter warrior = new Warrior(new KeyboardControl());

        // A Mage controlled by gamepad
        GameCharacter mage = new Mage(new GamepadControl());

        // A Warrior controlled by touch screen
        GameCharacter warriorMobile = new Warrior(new TouchControl());

        // Demonstration
        warrior.move("forward");
        warrior.attack();

        mage.move("left");
        mage.attack();

        warriorMobile.move("backward");
        warriorMobile.attack();
    }
}