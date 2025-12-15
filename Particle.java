import greenfoot.*;

public class Particle extends Actor
{
    private int life;
    private int maxLife;
    private int speed;
    private int direction;
    private int fadeSpeed;
    
    public Particle(int size, Color color, int speed, int life) {
        this.life = life;
        this.maxLife = life;
        this.speed = speed;
        this.fadeSpeed = 255 / life;
        
        GreenfootImage img = new GreenfootImage(size, size);
        img.setColor(color);
        img.fillOval(0, 0, size, size);
        setImage(img);
        
        direction = Greenfoot.getRandomNumber(360);
        setRotation(direction);
    }
    
    public void act() {
        move(speed);
        if (life > 0) {
            life--;
            GreenfootImage img = getImage();
            int alpha = img.getTransparency() - fadeSpeed;
            if (alpha < 0) alpha = 0;
            img.setTransparency(alpha);
            
            // Optional: slow down
            if (Greenfoot.getRandomNumber(10) == 0 && speed > 0) speed--;
            
        } else {
            getWorld().removeObject(this);
        }
    }
}
