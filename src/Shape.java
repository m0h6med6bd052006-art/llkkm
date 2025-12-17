import java.util.Date;

public abstract class Shape implements Drawable {
    private Date dateCreated;
    private String color;

    public Shape() {
        this.dateCreated = new Date();
        this.color = "black";
    }

    public Shape(String color) {
        this.dateCreated = new Date();
        this.color = color;
    }

    public Date getDateCreated() {
        return dateCreated;
    }



    public abstract double getArea();
    public abstract double getPerimeter();
}