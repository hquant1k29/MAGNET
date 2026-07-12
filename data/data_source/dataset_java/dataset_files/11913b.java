public class GPTCloneBench  {

 private static long factorial(int n, int depth)  {
	
    if (n <= 1)  {
		
        return 1;
			
    
		}
    System.out.println(repeat(' ', depth) + n);
		
    long fac = factorial(n - 1, depth + 1);
		
    System.out.printf(repeat(' ', depth) + "%d * %d = %d%n", fac, n, fac * n);
		
    return n * fac;
		

	}


}