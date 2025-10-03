// Concrete implementations of Control
public class TouchControl implements Control {
    public void move(String direction) {
        System.out.println("Character moves with touch screen: " + direction);
    }
    public void attack() {
        System.out.println("Attack triggered by touch (tap)");
    }
}
