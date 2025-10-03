// The "Implementation" side of the Bridge
// Control defines the low-level operations (how the character is controlled).
public interface Control {
    void move(String direction);
    void attack();
}
