// Concrete implementations of Control
public class KeyboardControl implements Control {
    public void move(String direction) {
        System.out.println("Character moves with keyboard: " + direction);
    }
    public void attack() {
        System.out.println("Attack triggered by keyboard (space bar)");
    }
}