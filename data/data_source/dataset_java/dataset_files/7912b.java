public class GPTCloneBench  {

public static double[][] amountOTP8(double[][] a, int x)  {
	
    x = Math.min(x, a.length);
		
    double[][] b = new double[x][x];
		
    IntStream.range(0, x).forEach(i -> IntStream.range(0, x).forEach(j -> b[i][j] = (double) a[i][j]));
		
    return b;
		

	}


}