public class GPTCloneBench  {

public static double[][] amountOTP10(double[][] a, int x)  {
	
    x = Math.min(x, a.length);
		
    double[][] b = new double[x][x];
		
    for (int i = 0;
		 i < x;
		 i++)  {
		
        for (int j = 0;
			 j < x;
			 j++) b[i][j] = a[i][j];
			
    
		}
    return b;
		

	}


}