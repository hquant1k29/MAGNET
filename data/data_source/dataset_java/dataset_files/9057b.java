public class GPTCloneBench  {

public static double[][] amountOTP9(double[][] a, int x)  {
	
    x = Math.min(x, a.length);
		
    double[][] b = new double[x][x];
		
    IntStream.range(0, x).forEach(i -> System.arraycopy(a[i], 0, b[i], 0, x));
		
    return b;
		

	}


}