// Concrete implementations of Control
public class GamepadControl implements Control {
    public void move(String direction) {
        System.out.println("Character moves with gamepad: " + direction);
    }
    public void attack() {
        System.out.println("Attack triggered by gamepad (button X)");
    }
}