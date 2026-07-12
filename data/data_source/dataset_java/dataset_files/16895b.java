public class GPTCloneBench  {

public static boolean check(double x1, double y1, double x2, double y2, double x, double y) {
	
    if(x1==x2) {
		
        return (Math.round(y1)<=Math.round(y) && Math.round(y)<=Math.round(y2)) ||
               (Math.round(y2)<=Math.round(y) && Math.round(y)<=Math.round(y1));
			
    
		}
    double slope=(y2-y1)/(x2-x1);
		
    double lineY = y1 + slope * (x-x1);
		
    return lineY==y;
		

	}


}