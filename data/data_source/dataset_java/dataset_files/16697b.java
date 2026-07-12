public class GPTCloneBench  {

public static boolean check(double x1, double y1, double x2, double y2, double x, double y) {
	
    if(x1 == x2) return (y1<y)?(y<=y2):(y2<=y && y<=y1);
		
    if(y1 == y2) return (x1<x)?(x<=x2):(x2<=x && x<=x1);
		
    return false;
		

	}


}