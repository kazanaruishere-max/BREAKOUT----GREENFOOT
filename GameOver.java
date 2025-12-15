import greenfoot.*;

public class GameOver extends Actor
{
    public GameOver(int score) {
        // Create a semi-transparent background for the GUI
        GreenfootImage img = new GreenfootImage(400, 300);
        img.setColor(new Color(0, 0, 0, 200));
        img.fill();
        
        // Draw Border
        img.setColor(Color.WHITE);
        img.drawRect(5, 5, 390, 290);
        
        // Draw Text
        img.setFont(new Font("Arial", true, false, 40));
        String title = "GAME OVER";
        int titleWidth = new GreenfootImage(title, 40, Color.WHITE, new Color(0,0,0,0)).getWidth();
        img.drawString(title, (400 - titleWidth)/2, 80);
        
        img.setFont(new Font("Arial", false, false, 30));
        String scoreText = "Score: " + score;
        int scoreWidth = new GreenfootImage(scoreText, 30, Color.WHITE, new Color(0,0,0,0)).getWidth();
        img.drawString(scoreText, (400 - scoreWidth)/2, 150);
        
        img.setFont(new Font("Arial", false, false, 20));
        String prompt = "Press 'R' to Restart";
        int promptWidth = new GreenfootImage(prompt, 20, Color.YELLOW, new Color(0,0,0,0)).getWidth();
        img.setColor(Color.YELLOW);
        img.drawString(prompt, (400 - promptWidth)/2, 230);
        
        setImage(img);
    }
    
    public void act() {
        if (Greenfoot.isKeyDown("r")) {
            Greenfoot.setWorld(new MyWorld());
        }
    }
}
