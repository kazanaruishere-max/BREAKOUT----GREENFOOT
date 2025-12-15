import greenfoot.*;

/**
 * SmoothMover allows for smooth sub-pixel movement.
 * It tracks exact coordinates using doubles.
 */
public abstract class SmoothMover extends Actor
{
    private double exactX;
    private double exactY;

    public SmoothMover() {
    }

    /**
     * Set the location using exact coordinates.
     */
    public void setLocation(double x, double y) {
        exactX = x;
        exactY = y;
        super.setLocation((int) (x + 0.5), (int) (y + 0.5));
    }

    /**
     * Set the location using integer coordinates.
     */
    @Override
    public void setLocation(int x, int y) {
        exactX = x;
        exactY = y;
        super.setLocation(x, y);
    }

    /**
     * Return the exact x-coordinate.
     */
    public double getExactX() {
        return exactX;
    }

    /**
     * Return the exact y-coordinate.
     */
    public double getExactY() {
        return exactY;
    }
}
