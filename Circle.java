package Lessons.ClassAndObjects.Circle7;

public class Circle
{
    private double radius;
    private String color;

    public double getRadius()
    {
        return radius;
    }
    public void setRadius(double r)
    {
        radius  = r;
    }
    public String getColor()
    {
        return color;
    }
    public void setColor(String c)
    {
        color = c;
    }

    public double computeArea()
    {
        return Math.PI * Math.pow(radius, 2);
    }
    public double computeDiameter()
    {
        return 2*radius;
    }
    public double computePerimeter()
    {
        return 2*Math.PI * radius;
    }
    public String toString()
    {
        return ("Radius: " +radius+ " Color: "+color);
    }
}
//for each instance variable you need a getter setter method.