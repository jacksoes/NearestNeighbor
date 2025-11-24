// Importing File Class
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {


        //load in data

        // 75 for train

        // 75 for test

        //function for Principle components optional

        //for each test calculate elucidean distance between all train
        // take k shortest distance to classify  
        
        Iris[] arr = read_data();

        System.out.println(arr[149].toString());


        Iris[] train = new Iris[75];
        Iris[] test = new Iris[75];

        Knn.testTrainSplit(arr, train, test);


      



        //System.out.println(Knn.calculateDistanceBetweenPoints(train[0].width, train[0].length, test[0].width, test[0].length));
        

        for(Iris data: test)
        {
            data.predict(train, 3);
        }




        int num = 0;
        for(int i = 0; i < test.length; i ++)
        {
            if(test[i].irisType.equals(test[i].PredictedIris))
                num++;
        }

        System.out.println(num);



        



    


    }


    public static Iris[] read_data(){


        Iris[] arr = new Iris[150];
        // Reading File
        int count = 0;
        try {
            File Obj = new File("src\\data\\iris.data");
            Scanner Reader = new Scanner(Obj);
          
            // Traversing File Data
          	while (Reader.hasNextLine()) {
                String data = Reader.nextLine().trim();
                if(data == "") continue;
                String[] parts = data.split(",");
                System.out.println("\nSplit by comma or exclamation mark:");
                arr[count] = new Iris(Double.parseDouble(parts[0]), Double.parseDouble(parts[1]), Double.parseDouble(parts[2]), Double.parseDouble(parts[3]), parts[4]);
                count++;
            for (String part : parts) {
            System.out.println(part);
        }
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
