public class Iris {

    
    private double length;
    private double width;
    private String irisType;




    public Iris(double sepalLength, double sepalWidth, double petalLength, double petalWidth, String irisType)
    {
        this.length = sepalLength * petalLength;
        this.width = sepalWidth * petalWidth;

        this.irisType = irisType;
    }


    public String toString(){


        return "length: " + this.length + "width: " + this.width + "type: " + this.irisType;
    }
}
