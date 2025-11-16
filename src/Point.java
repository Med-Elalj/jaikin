// public class Point {
//     public double x, y;
    
//     public Point(double x, double y) {
//         this.x = x;
//         this.y = y;
//     }
    
//     public Point(Point other) {
//         this.x = other.x;
//         this.y = other.y;
//     }
// }

public class Point {

     public double x,y;

     public Point(double x,double y){
        this.x=x;
        this.y=y;
     }

     public  Point (Point position){
        this.x=position.x;
        this.y=position.y;
     }
     
}