public class GPTCloneBench  {

public static boolean check(double x1, double y1, double x2, double y2, double x, double y) {
	
    if(x1==x2) {
		
        return Double.compare(y, Math.min(y1, y2)) >= 0 && Double.compare(y, Math.max(y1, y2)) <= 0;
			
    
		}
    double m = (y2-y1) / (x2-x1);
		
    double expectedY = m * (x - x1) + y1;
		
    return Math.abs(expectedY - y) < 1e-10;
		

	}


}