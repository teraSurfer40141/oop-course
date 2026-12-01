public final class Point implements Comparable<Point>{
    int x, y, z;
    Point(int x, int y, int z) {this.x = x; this.y = y; this.z = z;}
    public int compareTo(Point other){
        if (this.z == other.z){
            if (this.y == other.y){
                return Integer.compare(this.x, other.x);
            }
            else {
                return Integer.compare(this.y, other.y);
            }
        }
        else {
            return Integer.compare(this.z, other.z);
        }
    }
}
