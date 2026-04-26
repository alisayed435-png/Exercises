public class Triangle  extends GeometricObject{
   private double height;
   private double width;


   public Triangle(){
       super();
   }

    @Override
    public double getArea() {


        return height*width*0.5;
    }

    @Override
    public double getPerimeter(){
        return width;
    }
}
