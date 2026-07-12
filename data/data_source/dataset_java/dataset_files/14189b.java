public class GPTCloneBench  {

 public static double sqrt(int n) 
 {
	 
    double x0 = 1;
		 
    double x1 = (x0 + n/x0)/2;
		 
    while(Math.abs(x1-x0) > 0.000000000001) 
     {
		 
        x0 = x1;
			 
        x1 = (x0 + n/x0)/2;
			 
    
		} 
    return x1;
		 

	} 


}