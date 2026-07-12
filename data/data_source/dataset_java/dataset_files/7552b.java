public class GPTCloneBench  {

public static double[][] amountOTP4(double[][] a, int x)  {
	
    x = Math.min(x, a.length);
		
    double[][] b = new double[x][x];
		
    IntStream.range(0, x).forEach(i -> b[i] = Arrays.copyOf(a[i], x));
		
    return b;
		

	}


}