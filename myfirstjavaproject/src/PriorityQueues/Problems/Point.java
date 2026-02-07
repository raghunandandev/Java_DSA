package PriorityQueues.Problems;
//import java.util.PriorityQueue;
public class Point implements Comparable<Point> {
    
        int i;
        int x;
        int y;
        int distSq;
        public Point(int i, int x, int y, int distSq) {
            this.i = i;
            this.x = x;
            this.y = y;
            this.distSq = distSq;
        }

        @Override
        public int compareTo(Point that){
            return this.distSq - that.distSq;
        }
    
    // public static void main(String args[]){
    //     int points[][] = {{3,3},{5,-1},{-2,4}};
    //     int k=2;
    //     PriorityQueue<Point> point = new PriorityQueue<>();
    //     for(int i=0;i<points.length;i++){
    //         int distSq = points[i][0]*points[i][0] + points[i][1]*points[i][1];
    //         point.add(new Point(i,points[i][0],points[i][1],distSq));
    //     }

    //     for(int i=0;i<k;i++){
    //         System.out.println(point.remove().i);
    //     }
    // }
}
