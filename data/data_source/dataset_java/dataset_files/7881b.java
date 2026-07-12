public class GPTCloneBench  {

 public static double sqrt(int n)  {
	
    double start = 0;
		 
    double end = n;
		
    double mid = (start + end) / 2;
		
    while (Math.abs(mid * mid - n) > 0.000000000001)  {
		 
        if (mid * mid < n)  {
			
            start = mid;
				
            mid = (start + end) / 2;
				
        
			}
        else  {
			 
            end = mid;
				
            mid = (start + end) / 2;
				
        
			}
    
		}
    return mid;
		

	}


}