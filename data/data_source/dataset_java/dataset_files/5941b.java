public class GPTCloneBench  {

public static boolean check (double x1, double y1, double x2, double y2, double x, double y)  {
	
    if (x1 == x2)  {
		
        if(x1 <= x && x <= x2) 
            return y1 < y2 ? (y1 <= y && y <= y2) : (y2 <= y && y <= y1);
			
        else 
            return false;
			 
    
		}
    double m = (y2 - y1) / (x2 - x1);
		
    double r1 = x1 + m * y1;
		
    double r2 = x2 + m * y2;
		
    double r = x + m * y;
		
    if(r1 <= r && r <= r2) 
        return true;
		
    else 
        return false;
		

	}


}