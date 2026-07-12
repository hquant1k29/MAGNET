public class GPTCloneBench  {

public static boolean check (double x1, double y1, double x2, double y2, double x, double y)  {
	
    if (x1 == x2)  {
		
        double smallestY = Math.min(y1, y2);
			 
        double biggestY = Math.max(y1, y2);
			 
        return (smallestY <= y && y <= biggestY)? true:false;
			 
    
		}
    double m = (y2 - y1) / (x2 - x1);
		
    double r1 = x1 + m * y1;
		
    double r2 = x2 + m * y2;
		
    double r = x + m * y;
		
    double smallestR = Math.min(r1, r2);
		 
    double biggestR = Math.max(r1, r2);
		 
    return (smallestR <= r && r <= biggestR)? true:false;
		

	}


}