// Importing File Class
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {

          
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

        System.out.println(arr[149].toString());




    


    }
}
