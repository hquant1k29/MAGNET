public class GPTCloneBench  {

public static double [] [] amountOTP (double [] [] a, int x)  {
	
    int c = Math.min(x,a.length);
		
    double [] [] b = new double [x] [x];
		   
    for (int i = 0;
		
    i < c;
		 i++)
        for (int j = c-1;
		
        j >= 0;
		 j--) 
        b [i] [j] = a [i] [j];
		 
    return b;
		

	}


}