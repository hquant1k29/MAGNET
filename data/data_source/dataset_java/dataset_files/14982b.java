public class GPTCloneBench  {

private static long calculateFact(int value, int depth)  {
	
    System.out.println();
		
    if (value <= 1)  {
		
        return 1;
			
    
		}
    long fact = calculateFact(value - 1, depth + 1);
		
    System.out.println();
		
    return value * fact;
		 

	}


}