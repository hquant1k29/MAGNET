public class GPTCloneBench  {

public static boolean check(Double x1, Double y1, Double x2, Double y2, Double x, Double y) {
	
    if(x1.equals(x2)) return y >= Math.min(y1, y2) && y <= Math.max(y1, y2);
		
    double slope = (y2-y1)/(x2-x1);
		
    double newY = slope * (x - x1) + y1;
		
    return Math.abs((newY - y)) < 0.0001;
		

	}


}