import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Iris implements Comparable<Iris> {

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
      //  this.length = sepalLength * petalLength;
        //this.width = sepalWidth * petalWidth;
        this.irisType = irisType;
        this.x = sepalLength;
        this.y = sepalWidth;
        this.z = petalLength;
        this.w = petalWidth;

     

    }


     public void calculateDistanceBetweenPoints(
        double sepalLength, double sepalWidth, double petalLength, double petalWidth
     ) {
        this.distance = Math.sqrt(Math.pow((this.x - sepalLength), 2) + Math.pow((this.y - sepalWidth), 2) + Math.pow((this.z - petalLength), 2) + Math.pow((this.w - petalWidth), 2));
    }


    public void predict(Iris[] train_data, int n_neighbors)
    {

        // loop through train data and get distance

        PriorityQueue<Iris> minHeap = new PriorityQueue<>(Comparator.comparingDouble(iris -> iris.distance));

        for(int i = 0; i < train_data.length; i++)
        {
            train_data[i].calculateDistanceBetweenPoints(this.x, this.y, this.z, this.w); 
            minHeap.add(train_data[i]);
        }

        Iris[] neighbors = new Iris[n_neighbors];

        for(int i = 0; i < n_neighbors; i++)
        {
            neighbors[i] = minHeap.poll();
        }

        HashMap<String, Integer> map = new HashMap<>();

        for(int i = 0; i < n_neighbors; i++)
        {
        System.out.println(neighbors[i].toString());

        if(map.containsKey(neighbors[i].irisType))
        {
            map.put(neighbors[i].irisType, map.get(neighbors[i].irisType) + 1);
        }
        else
        {
        map.put(neighbors[i].irisType, 1);

        }

        }
        System.out.println("-------------------------");


        String maxKey = null;
        int maxVal = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxVal) {
                maxVal = entry.getValue();
                maxKey = entry.getKey();
            }
        }

        System.out.println("Key with highest value: " + maxKey + " = " + maxVal);




        this.PredictedIris = maxKey;



    }

    public String toString() {
        return "x: " + this.x + "y: " + this.y + "z: " + this.z + "w: " + this.w + "iris type: " + this.irisType;
    }

  


    //public String predict_iris(int k_neighbors, Iris[] trainData){


    //}


}
