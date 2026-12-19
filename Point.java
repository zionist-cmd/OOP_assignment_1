package models;


public class Point {
    private double x;
    private double y;


    // constructor having both parameters
    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    public double distance(Point dest) {
        return Math.sqrt(Math.pow(dest.x - x, 2) + Math.pow(dest.y - y, 2));
    }// - distance from current point to the dest point


    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
