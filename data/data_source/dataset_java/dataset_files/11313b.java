public class GPTCloneBench  {

private static long recFactorial(int n, int depth)  {
	
    System.out.println();
		
    if (n <= 1)  {
		
        return 1;
			
    
		}
    long fac = recFactorial(n - 1, depth + 1);
		
    System.out.println();
		
    return n * fac;
		 

	}


}