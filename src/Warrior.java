// Refined Abstractions: specific types of characters
public class Warrior extends GameCharacter {
    public Warrior(Control c) { super(c); }
    public void move(String direction) {
        System.out.print("Warrior -> ");
        control.move(direction);
    }
    public void attack() {
        System.out.print("Warrior -> ");
        control.attack();
    }
}