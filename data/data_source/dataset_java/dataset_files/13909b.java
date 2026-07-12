public class GPTCloneBench  {

private static long factCalculation(int x, int depth)  {
	
    System.out.println();
		
    if (x <= 1)  {
		
        return 1;
			
    
		}
    long result = factCalculation(x - 1, depth + 1);
		
    System.out.println();
		
    return x * result;
		 

	}


}