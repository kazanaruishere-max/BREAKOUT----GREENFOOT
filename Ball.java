import greenfoot.*;

public class Ball extends SmoothMover
{
    private double speed = 6.0; // Increased base speed for smoothness
    private double dx = 0; // Delta X
    private double dy = 0; // Delta Y
    private int radius = 10;
    private boolean isStuck = true;

    public Ball() {
        createImage();
        dx = speed; // Initial diagonal 
        dy = -speed;
    }
    
    private void createImage() {
        int d = radius * 2;
        GreenfootImage img = new GreenfootImage(d + 1, d + 1); // +1 prevents clipping
        
        // Base Circle
        img.setColor(Color.WHITE);
        img.fillOval(0, 0, d, d);
        
        // Glow effect (faked with transparency)
        img.setColor(new Color(255, 255, 255, 100));
        img.drawOval(0, 0, d, d);
        
        setImage(img);
    }

    public void act()
    {
        if (isStuck) {
            followPaddle();
            checkLaunch();
        } else {
            spawnTrail();
            moveBall();
            checkCollisions();
            checkOutBounds();
        }
    }
    
    private void spawnTrail() {
        if (getWorld() != null) {
            Particle p = new Particle(radius, new Color(255, 255, 255), 0, 10);
            p.getImage().setTransparency(100); // Start ghost-like
            getWorld().addObject(p, getX(), getY());
        }
    }
    
    // Setup ball on paddle before launch
    private void followPaddle() {
        World w = getWorld();
        if (w == null) return;
        
        Paddle p = (Paddle) w.getObjects(Paddle.class).get(0);
        if (p != null) {
            setLocation(p.getX(), p.getY() - 20);
        }
    }
    
    private void checkLaunch() {
        if (Greenfoot.mouseClicked(null)) {
            isStuck = false;
            // Randomize start direction slightly
            if (Greenfoot.getRandomNumber(2) == 0) dx = -dx;
        }
    }

    private void moveBall() {
        setLocation(getExactX() + dx, getExactY() + dy);
    }
    
    private void checkCollisions() {
        // Wall Collisions
        if (getExactX() <= radius) {
            dx = Math.abs(dx); // Bounce Right
        } 
        else if (getExactX() >= getWorld().getWidth() - radius) {
            dx = -Math.abs(dx); // Bounce Left
        }
        
        if (getExactY() <= radius) {
            dy = Math.abs(dy); // Bounce Down
        }

        // Paddle Collision
        Actor paddle = getOneIntersectingObject(Paddle.class);
        if (paddle != null && dy > 0) { // Only bounce if moving down
            dy = -dy; // Bounce Up
            
            // Adjust angle based on hit position (relative to center)
            int offset = getX() - paddle.getX();
            dx = dx + (offset / 5.0); // Stronger spin effect 
            
            // Cap max horizontal speed to prevent glitching
            if (dx > speed * 1.5) dx = speed * 1.5;
            if (dx < -speed * 1.5) dx = -speed * 1.5;
            
            // Push out of paddle to prevent sticking
            setLocation(getExactX(), paddle.getY() - 15); 
            
            ((Paddle)paddle).flash();
        }
        
        // Brick Collision
        Actor brick = getOneIntersectingObject(Brick.class);
        if (brick != null) {
            // Determine bounce direction (Vertical or Horizontal)
            // Simple approach: Reverse Y if we are mostly above/below, Reverse X otherwise
            
            // Distance from centers
            double distY = Math.abs(getExactY() - brick.getY());
            double distX = Math.abs(getExactX() - brick.getX());
            
            // Since bricks are wider than tall, we prioritize Y bounce unless we are clearly hitting side
            if (distX > ((Brick)brick).getWidth() / 2.0 - 5) {
                dx = -dx; // Side hit
            } else {
                dy = -dy; // Top/Bottom hit
            }
            
            ((Brick)brick).hit();
            ((MyWorld)getWorld()).addScore(10);
            
            // Optional: Increase speed slightly
            // speed += 0.1;
        }
    }
    
    private void checkOutBounds() {
        if (getExactY() > getWorld().getHeight()) {
           World w = getWorld();
           w.removeObject(this); // Remove ball FIRST
           ((MyWorld)w).loseLife(); // Then spawn new ball
        }
    }
}
