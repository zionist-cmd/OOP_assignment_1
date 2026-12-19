package models;
import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>(); // container of Points (e.g. ArrayList<Point>)

    // addPoint(Point) - adds to the container

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        if (points.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < points.size(); i++) {

            sum += points.get(i).distance(points.get((i + 1) % points.size()));
        }

        return sum;
    }

    public double getAverageSide() {
        if (points.isEmpty()) {
            return 0;
        }
        double avg;
        avg = calculatePerimeter() / points.size();
        return avg;
    }

    public double getLongestSide() {
        if (points.isEmpty()) {
            return 0;
        }
        double max = 0;
        double pr;
        for (int i = 0; i < points.size(); i++) {

            pr = points.get(i).distance(points.get((i + 1) % points.size()));

            if (pr > max) {
                max = pr;
            }
        }


        return max;
    }
}
