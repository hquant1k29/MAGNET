public class GPTCloneBench  {

public static boolean check(double x1, double y1, double x2, double y2, double x, double y) {
	
    return y >= Math.min(y1,y2) && y <= Math.max(y1,y2)
           && x >= Math.min(x1,x2) && x <= Math.max(x1,x2);
		

	}


}