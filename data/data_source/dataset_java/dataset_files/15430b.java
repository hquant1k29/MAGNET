public class GPTCloneBench  {

public static boolean check(double x1, double y1, double x2, double y2, double x, double y) {
	
    double slope, intercept;
		
    if(x1 != x2) {
		
        slope = (y2 - y1) / (x2 - x1);
			
        intercept = y1 - (slope * x1);
			
        double new_y = (slope * x) + intercept;
			
        return Math.abs(new_y - y) < 0.001;
			
    
		} else return y >= Math.min(y1, y2) && y <= Math.max(y1, y2);
		

	}


}