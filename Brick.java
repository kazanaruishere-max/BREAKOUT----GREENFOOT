import greenfoot.*;

public class Brick extends Actor
{
    private int width;
    private int height;
    private Color color;
    
    public Brick(int width, int height, Color color) {
        this.width = width;
        this.height = height;
        this.color = color;
        updateImage();
    }
    
    private void updateImage() {
        GreenfootImage img = new GreenfootImage(width, height);
        
        // Base color
        img.setColor(color);
        img.fillRect(0, 0, width, height);
        
        // 3D Bevel effect
        img.setColor(new Color(255, 255, 255, 100)); // Light
        img.drawLine(0, 0, width, 0);
        img.drawLine(0, 0, 0, height);
        
        img.setColor(new Color(0, 0, 0, 100)); // Shadow
        img.drawLine(width-1, 0, width-1, height);
        img.drawLine(0, height-1, width, height-1);
        
        // Inner detail
        img.setColor(color.darker());
        img.fillRect(5, 5, width-10, height-10);
        
        setImage(img);
    }
    
    public void hit() {
        createExplosion();
        getWorld().removeObject(this);
    }
    
    private void createExplosion() {
        for(int i = 0; i < 15; i++) {
            int speed = Greenfoot.getRandomNumber(4) + 2;
            int size = Greenfoot.getRandomNumber(5) + 3;
            getWorld().addObject(new Particle(size, color, speed, 30), getX(), getY());
        }
    }

    public int getWidth() {
        return width;
    }
    
    public int getHeight() {
        return height;
    }
}
