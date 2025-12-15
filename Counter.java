import greenfoot.*;

public class Counter extends Actor
{
    private int value = 0;
    private String prefix;
    
    public Counter(String prefix) {
        this.prefix = prefix;
        updateImage();
    }
    
    public void add(int score) {
        value += score;
        updateImage();
    }
    
    public void setValue(int newValue) {
        value = newValue;
        updateImage();
    }
    
    public int getValue() {
        return value;
    }
    
    private void updateImage() {
        // Transparent background, white text
        GreenfootImage img = new GreenfootImage(new String(prefix + value), 24, Color.WHITE, new Color(0, 0, 0, 0));
        setImage(img);
    }
}
