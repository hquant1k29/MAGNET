public class GPTCloneBench  {

public static boolean check(double x1, double y1, double x2, double y2, double x, double y) {
	
    double a = (x1!=x2)? ((y2-y1)/(x2-x1)) : 0;
		
    double b = y1 - (a*x1);
		
    double c = y-(a*x)-b;
		
    return Math.abs(c) <= 0.0001;
		

	}


}