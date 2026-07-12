public class GPTCloneBench  {

public static boolean check(double x1, double y1, double x2, double y2, double x, double y) {
	
    final double EPSILON = 1E-9;
		
    return Math.abs((x-x1)*(y2-y1) - (y-y1)*(x2-x1)) < EPSILON;
		

	}


}