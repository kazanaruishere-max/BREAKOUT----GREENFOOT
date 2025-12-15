import greenfoot.*;

public class Paddle extends Actor
{
    private int width = 100;
    private int height = 20;
    
    public Paddle() {
        updateImage();
    }
    
    private void updateImage() {
        GreenfootImage img = new GreenfootImage(width, height);
        
        // Smooth rounded rectangle style
        img.setColor(new Color(52, 152, 219)); // Blue
        img.fillOval(0, 0, height, height); // Left cap
        img.fillOval(width - height, 0, height, height); // Right cap
        img.fillRect(height/2, 0, width - height, height); // Center body
        
        // Highlight logic for 3D effect
        img.setColor(new Color(133, 193, 233)); // Lighter Blue
        img.fillRect(height/2, 2, width - height, height/2 - 2);
        
        setImage(img);
    }
    
    private int flashTimer = 0;

    public void act()
    {
        followMouse();
        if (flashTimer > 0) {
            flashTimer--;
            if (flashTimer == 0) updateImage();
        }
    }
    
    public void flash() {
        flashTimer = 5;
        getImage().setColor(Color.WHITE);
        getImage().fill();
    }
    
    private void followMouse() {
        MouseInfo mouse = Greenfoot.getMouseInfo();
        if (mouse != null) {
            int mx = mouse.getX();
            // Clamp to world bounds
            if (mx < width/2) mx = width/2;
            if (mx > getWorld().getWidth() - width/2) mx = getWorld().getWidth() - width/2;
            
            setLocation(mx, getY());
        }
    }
    
    public int getWidth() {
        return width;
    }
}
