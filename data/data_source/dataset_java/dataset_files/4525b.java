public class GPTCloneBench  {

public static double [] [] amountOTP (double [] [] a, int x)  {
	
    double [] [] b = new double [x] [x];
		
    x = Math.min (x, a.length);
		
    for (int i = x;
		
    i --> 0;
		) for (int j = x;
		
    j --> 0;
		) b [i] [j] = a [i] [j];
		
    return b;
		

	}


}