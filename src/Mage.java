// Refined Abstractions: specific types of characters
public class Mage extends GameCharacter {
    public Mage(Control c) { super(c); }
    public void move(String direction) {
        System.out.print("Mage -> ");
        control.move(direction);
    }
    public void attack() {
        System.out.print("Mage -> ");
        control.attack();
    }
}