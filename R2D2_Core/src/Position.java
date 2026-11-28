import java.awt.*;

public class Position {
    double x;
    double y;

    Position(double x, double y){
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString(){
        return "x : " + x + " y : " + y;
    }

    double distanceTo(Position other){
        double coeffX = other.x - x;
        double coeffY = other.y - y;

        return Math.sqrt(coeffX * coeffX + coeffY * coeffY);
    }

    double slopeTo(Position other){
        return (other.y - y) / (other.x - x);
    }

    Position slopeSeparate(Position other){
        return new Position(other.x - x, other.y - y);
    }

    Position normalizeSpeed(Position other, double speed){
        double coeffX = slopeSeparate(other).x;
        double coeffY = slopeSeparate(other).y;
        double distance = distanceTo(other);

        return new Position(coeffX / distance * speed, coeffY / distance * speed);
    }

    void move(double moveX, double moveY){
        x += moveX;
        y += moveY;
    }

    void drawSquare(Color color, double size){
        StdDraw.setPenColor(color);
        StdDraw.filledSquare(x, y, size);
    }

    void drawText(Color color, String input){
        StdDraw.setPenColor(color);
        StdDraw.text(x, y, input);
    }
}
