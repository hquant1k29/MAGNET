public class GPTCloneBench  {

public static boolean check(double x1, double y1, double x2, double y2, double x, double y) {
	
    double a = (y2 - y1);
		
    double b = (x1 - x2);
		
    double c = a*(x1) + b*(y1);
		
    return (Math.abs(a*(x) + b*(y) - c) >= 0);
		

	}


}