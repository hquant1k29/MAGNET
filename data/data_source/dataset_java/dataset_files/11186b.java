public class GPTCloneBench  {

private static long getFactorial(int a, int depth)  {
	
    System.out.println();
		
    if(a <= 1) {
		
        return 1;
			
    
		}
    long result = getFactorial(a - 1, depth + 1);
		
    System.out.println();
		
    return a * result;
		 
    

	}

}