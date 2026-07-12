public class GPTCloneBench  {

 public static double sqrt(int n)  {
	 
    double result = n;
		 
    double x = n;
		 
    double epsilon = 0.000001;
		 
    while(Math.abs (x - result/x) > epsilon*result) result = (x + result/x)/2;
		 
    return result;
		

	}


}