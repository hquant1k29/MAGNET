public class GPTCloneBench  {

public static boolean check(double x1, double y1, double x2, double y2, double x, double y) {
	
    if(x1==x2) {
		
        return y>=Math.min(y1,y2) && y<=Math.max(y1,y2);
			
    
		}else {
		
        double m=(y2-y1)/(x2-x1);
			
        double b=y1-m*x1;
			
        return Math.abs(y-(m*x+b))<0.00001;
			
    
		}

	}


}