import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Knn {

    Iris[] train_data;

    int n_neighbors;

    public Knn(int n_neighbors) {
        this.n_neighbors = n_neighbors;
    }

    public void fit(Iris[] train_data) {
        this.train_data = train_data;

    }

    public String predict(Iris test_data) {
        PriorityQueue<Iris> minHeap = new PriorityQueue<>(Comparator.comparingDouble(iris -> iris.distance));

        // add train data to min heap based on distance

        for (int i = 0; i < train_data.length; i++) {
            train_data[i].calculateDistanceBetweenPoints(test_data.x, test_data.y, test_data.z, test_data.w);
            minHeap.add(train_data[i]);
        }

        //take the train data with minimun distance as neighbors.

        Iris[] neighbors = new Iris[n_neighbors];

        for (int i = 0; i < n_neighbors; i++) {
            neighbors[i] = minHeap.poll();
        }



        //use hashmap to track class frequency
        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n_neighbors; i++) {

            if (map.containsKey(neighbors[i].irisType)) {
                map.put(neighbors[i].irisType, map.get(neighbors[i].irisType) + 1);
            } else {
                map.put(neighbors[i].irisType, 1);

            }

        }
        //pick the most frequent class between neighbors

        String maxKey = null;
        int maxVal = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxVal) {
                maxVal = entry.getValue();
                maxKey = entry.getKey();
            }
        }

        //return predicted value
        String PredictedIris = maxKey;
        return PredictedIris;

    }

    public double score(Iris[] test) {

        int num = 0;
        for (int i = 0; i < test.length; i++) {
            if (test[i].irisType.equals(test[i].PredictedIris))
                num++;
        }

        return (num / (double) test.length) * 100;

    }
}
