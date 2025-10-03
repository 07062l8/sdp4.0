// The "Abstraction" side of the Bridge
// GameCharacter defines the high-level interface (what the character can do).
public abstract class GameCharacter {
    protected Control control; // Bridge link to the implementation
    public GameCharacter(Control c){
        control = c;
    }
    public abstract void move(String direction);
    public abstract void attack();
}
