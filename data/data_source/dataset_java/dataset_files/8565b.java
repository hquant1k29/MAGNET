public class GPTCloneBench  {

public static double[][] amountOTP3(double[][] a, int x)  {
	
    x = Math.min(x, a.length);
		
    double[][] b = new double[x][x];
		
    Arrays.stream(b).forEach(rows -> System.arraycopy(a, 0, rows, 0, x));
		
    return b;
		

	}


}