public class GPTCloneBench  {

private static long factFunction(int n, int depth)  {
	
    System.out.println();
		
    if (n <= 1)  {
		
        return 1;
			
    
		}
    long factorial = factFunction(n - 1, depth + 1);
		
    System.out.println();
		
    return n * factorial;
		

	}


}