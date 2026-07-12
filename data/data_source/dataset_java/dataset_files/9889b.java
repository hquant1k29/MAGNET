public class GPTCloneBench  {

public static double [][] amountOTP (double [] [] a, int x)  {
	 
    double [] [] b = new double [x] [x];
		 
    x = Math.min (x, a.length);
		 
    int min = x;
		 
    for (int i = 0;
		 i < min;
		 i++)  {
		 
        for (int j = 0;
			 j < min;
			 j++)  {
			 
            b[i][j] = a[i][j];
				 
        
			} 
    
		} 
    return b;
		 

	}


}