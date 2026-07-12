public class GPTCloneBench  {

 public static double sqrt(int n) 
 {
	 
    double x = n;
		 
    double y = 1;
		 
    double epsilon = 0.000001;
		   
    while(Math.abs(x - y) > epsilon) 
     {
		 
        x = (x + y)/2;
			 
        y = n/x;
			 
    
		} 
    return x;
		 

	} 


}