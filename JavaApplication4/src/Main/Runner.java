package Main;

import java.util.List;

/**
 * GitHub:
 * https://github.com/Vanier-ComputerScience/420-sf3-re-assignmnet-02-2025-fall-Nads24
 *
 * Author: Nads
 */
public class Runner {

    static List<Runner> getRunner() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private String name;
    private String number;
    private String color;
    private double xPosition;
    private double speed;
    private boolean finished;
    private String imagePath;

    public Runner(String name, String number, String color, double startX, String imagePath) {
        this.name = name;
        this.number = number;
        this.color = color;
        this.xPosition = startX;
        this.speed = Math.random() * 50 + 50;
        this.finished = false;
        this.imagePath = imagePath;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    public String getColor() {
        return color;
    }

    public double getXPosition() {
        return xPosition;
    }

    public double getSpeed() {
        return speed;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setXPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public void updatePosition(double time) {
        if (!finished) {
            xPosition += speed * time;
        }
    }
    public void setImagePath (String imagePath){
        this.imagePath = imagePath;
    }
    public String getImagePath() {
    return imagePath;
}
}
