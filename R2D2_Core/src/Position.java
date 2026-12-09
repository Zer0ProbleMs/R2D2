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

    // Renvoie le coeff directeur entre deux points
    double slopeTo(Position other){
        return (other.y - y) / (other.x - x);
    }

    // Renvoie le coeff directeur entre deux points de manière séparé X et Y
    Position slopeSeparate(Position other){
        return new Position(other.x - x, other.y - y);
    }

    // Renvoie la distance entre deux points
    double distanceTo(Position other){
        Position slope = slopeSeparate(other);
        return Math.sqrt((slope.x * slope.x) + (slope.y * slope.y));
    }

    // Normalize la vitesse tel que dans un angle de 45°,
    // la vitesse se la même quà un angle de 90° ou 0°
    Position normalizeVector(Position other, double speed){
        double coeffX = slopeSeparate(other).x;
        double coeffY = slopeSeparate(other).y;
        double distance = distanceTo(other);

        return new Position(coeffX / distance * speed,
                coeffY / distance * speed);
    }

    // Permet de bouger les points X et Y par des valeurs choisies
    void move(double moveX, double moveY){
        x += moveX;
        y += moveY;
    }

    // Permet de dessiner un trait animé d'un point à un autre
    void drawMoveTo(Position other, double speed){
        while (distanceTo(other) > speed){
            double initX = x;
            double initY = y;

            move(normalizeVector(other, speed).x, normalizeVector(other, speed).y);
            System.out.println(x + "" + y);

            StdDraw.line(initX, initY, x, y);
        }
        x = other.x;
        y = other.y;
        System.out.println(x + " " + y);
    }

    // Permet faire un trait d'un pas de distance choisi.
    // Similaire au drawMoveTo mais n'a pas de boucle pour plus de libertées
    void drawMoveStep(Position other, double stepSize){
        double initX = x;
        double initY = y;

        move(normalizeVector(other, stepSize).x, normalizeVector(other, stepSize).y);
        System.out.println(x + "" + y);

        StdDraw.line(initX, initY, x, y);
        System.out.println(x + " " + y);
    }

    // Dessine un carré d'une couleur choisie
    void drawSquare(Color color, double size, boolean filled){
        StdDraw.setPenColor(color);
        if (filled)
            StdDraw.filledSquare(x, y, size);
        else
            StdDraw.square(x, y, size);
    }

    // Dessine un cercle d'une couleur choisie
    void drawCircle(Color color, double radius, boolean filled){
        StdDraw.setPenColor(color);
        if (filled)
            StdDraw.filledCircle(x, y, radius);
        else
            StdDraw.circle(x, y, radius);
    }

    // Dessine un texte d'une couleur choisie
    void drawText(Color color, String input){
        StdDraw.setPenColor(color);
        StdDraw.text(x, y, input);
    }
}
