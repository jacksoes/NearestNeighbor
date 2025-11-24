import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;

public class Knn {

    Iris[] train_data;

    

    public static void testTrainSplit(Iris[] data, Iris[] test, Iris[] train) {

        int train_index = 0;
        int test_index = 0;
        for (int i = 0; i < data.length; i++) {
            if (i % 2 == 0) {
                train[train_index] = data[i];
                train_index++;
            } else {
                test[test_index] = data[i];
                test_index++;
            }

        }

    }

   


    public void setTrainData(Iris[] data)
    {
        this.train_data = data;
    }

}
