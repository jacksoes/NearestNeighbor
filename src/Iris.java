import java.util.PriorityQueue;

public class Iris {

    private double length;
    private double width;
    private String irisType;

    private String PredictedIris;


    public Iris(double sepalLength, double sepalWidth, double petalLength, double petalWidth, String irisType) {
        this.length = sepalLength * petalLength;
        this.width = sepalWidth * petalWidth;
        this.irisType = irisType;

        PriorityQueue<Integer> neighbors = new PriorityQueue<>();

    }

    public String toString() {
        return "length: " + this.length + "width: " + this.width + "type: " + this.irisType;
    }

    public double calculateDistanceBetweenPoints(
            double x1,
            double y1,
            double x2,
            double y2) {
        return Math.sqrt((y2 - y1) * (y2 - y1) + (x2 - x1) * (x2 - x1));
    }


    //public String predict_iris(int k_neighbors, Iris[] trainData){


    //}


}
