import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Iris {

    public double length;
    public double width;
    public String irisType;

    public double x;
    public double y;
    public double z;
    public double w;

    public double distance;
    public String PredictedIris;

    public Iris(double sepalLength, double sepalWidth, double petalLength, double petalWidth, String irisType) {
        // this.length = sepalLength * petalLength;
        // this.width = sepalWidth * petalWidth;
        this.irisType = irisType;
        this.x = sepalLength;
        this.y = sepalWidth;
        this.z = petalLength;
        this.w = petalWidth;

    }

    public void calculateDistanceBetweenPoints(
            double sepalLength, double sepalWidth, double petalLength, double petalWidth) {
        this.distance = Math.sqrt(Math.pow((this.x - sepalLength), 2) + Math.pow((this.y - sepalWidth), 2)
                + Math.pow((this.z - petalLength), 2) + Math.pow((this.w - petalWidth), 2));
    }

    

    public String toString() {
        return "x: " + this.x + "y: " + this.y + "z: " + this.z + "w: " + this.w + "iris type: " + this.irisType;
    }

    public void setPredicted(String predictedIris) {
        this.PredictedIris = predictedIris;
    }

}
