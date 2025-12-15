import greenfoot.*;

public class MyWorld extends World
{
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    // Game States
    public static final int STATE_MENU = 0;
    public static final int STATE_PLAYING = 1;
    public static final int STATE_GAME_OVER = 2;
    public static final int STATE_LEVEL_TRANSITION = 3;
    
    public int gameState = STATE_MENU;
    public int currentLevel = 1;

    public MyWorld()
    {    
        // Create a new world with 800x600 cells with a cell size of 1x1 pixels.
        super(WIDTH, HEIGHT, 1); 
        prepare();
        showStartScreen();
    }
    
    public void act() {
        if (gameState == STATE_MENU) {
            checkStart();
        } else if (gameState == STATE_GAME_OVER) {
            // GameOver actor handles restart
        }
    }
    
    private void checkStart() {
        if (Greenfoot.isKeyDown("space")) {
            gameState = STATE_PLAYING;
            // Clear Title Screen Text
            showText("", WIDTH/2, HEIGHT/2 - 40);
            showText("", WIDTH/2, HEIGHT/2 + 20);
            showText("", WIDTH/2, HEIGHT/2 + 60);
            startGame();
        }
    }
    

    
    private void showStartScreen() {
        showText("BREAKOUT", WIDTH/2, HEIGHT/2 - 40);
        showText("Press SPACE to Start", WIDTH/2, HEIGHT/2 + 20);
        showText("Use Mouse to Move", WIDTH/2, HEIGHT/2 + 60);
    }
    
    private void startGame() {
        // Ensure objects are ready
        if (getObjects(Ball.class).isEmpty()) {
            Ball ball = new Ball();
            addObject(ball, WIDTH / 2, HEIGHT - 80);
        }
    }

    private void gameOver() {
        gameState = STATE_GAME_OVER;
        addObject(new GameOver(scoreCounter.getValue()), WIDTH/2, HEIGHT/2);
    }

    private void createBricks(int level) {
        int rows = 4 + level; // Increase rows per level
        if (rows > 8) rows = 8; // Cap rows
        
        int cols = 10;
        int brickWidth = 70;
        int brickHeight = 25;
        int gap = 10;
        
        int startX = (WIDTH - (cols * (brickWidth + gap))) / 2 + brickWidth / 2;
        int startY = 80;

        Color[] colors = {
            new Color(231, 76, 60),   // Red
            new Color(230, 126, 34),  // Orange
            new Color(241, 196, 15),  // Yellow
            new Color(46, 204, 113),  // Green
            new Color(52, 152, 219)   // Blue
        };

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // Different pattern for Level 2+
                if (level > 1 && (r + c) % 2 == 0) continue; // Checkerboard skip for variety? Maybe too hard.
                // Let's just do standard blocks but shift colors
                
                Brick brick = new Brick(brickWidth, brickHeight, colors[(r + level - 1) % colors.length]);
                addObject(brick, startX + c * (brickWidth + gap), startY + r * (brickHeight + gap));
            }
        }
    }
    
    public Counter scoreCounter;
    public Counter livesCounter;
    public int lives = 3;

    private void prepare()
    {
        // 1. Draw Background (Dark sleek look)
        GreenfootImage bg = getBackground();
        bg.setColor(new Color(20, 20, 30)); // Very dark blue/grey
        bg.fill();
        
        // Add subtle grid lines for "Drafting" look
        bg.setColor(new Color(40, 40, 50));
        for(int i = 0; i < WIDTH; i += 50) {
            bg.drawLine(i, 0, i, HEIGHT);
        }
        for(int i = 0; i < HEIGHT; i += 50) {
            bg.drawLine(0, i, WIDTH, i);
        }

        // 2. Add Objects
        Paddle paddle = new Paddle();
        addObject(paddle, WIDTH / 2, HEIGHT - 50);

        // Ball is added in startGame() to prevent early movement
        // Ball ball = new Ball();
        // addObject(ball, WIDTH / 2, HEIGHT - 80);
        
        scoreCounter = new Counter("Score: ");
        addObject(scoreCounter, 60, 20);
        
        livesCounter = new Counter("Lives: ");
        livesCounter.setValue(lives);
        addObject(livesCounter, WIDTH - 60, 20);
        
        createBricks(currentLevel);
    }
    
    public void loseLife() {
        lives--;
        livesCounter.setValue(lives);
        if (lives <= 0) {
            gameOver();
        } else {
            // Reset ball
            resetBall();
        }
    }
    
    public void resetBall() {
         if (getObjects(Ball.class).isEmpty()) {
            Ball ball = new Ball();
            addObject(ball, WIDTH / 2, HEIGHT - 80);
         }
    }
    
    public void addScore(int points) {
        scoreCounter.add(points);
        if (getObjects(Brick.class).isEmpty()) {
            nextLevel();
        }
    }
    
    private void nextLevel() {
        currentLevel++;
        showText("LEVEL " + currentLevel, WIDTH/2, HEIGHT/2);
        Greenfoot.delay(100); // Small pause
        showText("", WIDTH/2, HEIGHT/2);
        
        // Clear old balls just in case
        removeObjects(getObjects(Ball.class));
        
        createBricks(currentLevel);
        resetBall();
    }
    

    
    private void gameWin() {
        showText("YOU WIN!", WIDTH/2, HEIGHT/2);
        Greenfoot.stop();
    }
}
