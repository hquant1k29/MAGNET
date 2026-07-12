public class GPTCloneBench  {

 public static double sqrt(int n)  {
	 
    double x0 = 0;
		 
    double x1 = n/2;
		 
    double epsilon = 0.00000000001;
		 
  
    while (Math.abs(x0 - x1) > epsilon) 
     {
		 
        x1 = (x0 + x1) / 2;
			 
        x0 = n / x1;
			 
    
		} 
  
    return x1;
		 

	}


}