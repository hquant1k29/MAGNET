public class GPTCloneBench  {

 public static double sqrt(int n) 
 {
	 
    double x0 = 1;
		 
  
    double epsilon = 0.00000000001;
		 
    while ((x0 * x0) - n > epsilon) 
     {
		 
        x0 = (x0 + n / x0) / 2;
			 
    
		} 
  
    return x0;
		 

	} 


}