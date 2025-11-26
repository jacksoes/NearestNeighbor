// Importing File Class
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class NearestNeighbor {
    public static void main(String[] args) throws Exception {

        // initalize parameters
        String trainName = args[0];
        String testName = args[1];
        int n_neighbors = Integer.parseInt(args[2]);
        
        // read train/test data
        Iris[] train;
        Iris[] test;
        train = read_data("data/" + trainName, 75);
        test = read_data("data/" + testName, 75);

        //testTrainSplit(arr, train, test);


        // fit model (set train array)
        Knn model = new Knn(n_neighbors);
        model.fit(train);



        

        // predict iris
        for(Iris data: test)
        {
            String iris = model.predict(data);
            data.setPredicted(iris);
        }


        double acc = model.score(test);
        System.out.printf("Total Accuracy Score: %.2f%n", acc);

    }

/*    public static void testTrainSplit(Iris[] data, Iris[] test, Iris[] train) {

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

       

    }*/


    public static Iris[] read_data(String path, int arrLen){

        /* 
        Iris[] arr = new Iris[150];
        // Reading File
        int count = 0;
        try {
            File Obj = new File("data/iris.data");

            Scanner Reader = new Scanner(Obj);
          
            // Traversing File Data
          	while (Reader.hasNextLine()) {
                String data = Reader.nextLine().trim();
                if(data == "") continue;
                String[] parts = data.split(",");
                arr[count] = new Iris(Double.parseDouble(parts[0]), Double.parseDouble(parts[1]), Double.parseDouble(parts[2]), Double.parseDouble(parts[3]), parts[4]);
                count++;
        
            }
          
            Reader.close();
        }
        
        // Exception Cases
        catch (FileNotFoundException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
        return arr;
        */


        Iris[] arr = new Iris[arrLen];
        // Reading File
        int count = 0;
        try {
            File Obj = new File(path);

            Scanner Reader = new Scanner(Obj);
          
            // Traversing File Data
          	while (Reader.hasNextLine()) {
                String data = Reader.nextLine().trim();
                if(data == "") continue;
                String[] parts = data.split(",");
                arr[count] = new Iris(Double.parseDouble(parts[0]), Double.parseDouble(parts[1]), Double.parseDouble(parts[2]), Double.parseDouble(parts[3]), parts[4]);
                count++;
        
            }
          
            Reader.close();
        }
        
        // Exception Cases
        catch (FileNotFoundException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
        return arr;

    }
}
