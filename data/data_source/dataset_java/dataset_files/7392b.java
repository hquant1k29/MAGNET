public class GPTCloneBench  {

public static double[][] amountOTP1(double[][] a, int x)  {
	
    x = Math.min(x, a.length);
		
    double[][] b = new double[x][x];
		
    IntStream.range(0, x).forEach(i -> IntStream.range(0, x).forEach(j -> b[i][j] = a[i][j]));
		
    return b;
		

	}


}