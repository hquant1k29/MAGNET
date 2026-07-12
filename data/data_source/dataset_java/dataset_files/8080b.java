public class GPTCloneBench  {

private static long compute_factorial (int num, int depth)  {
	
    System.out.println("Factorial("+num+")");
		
    if (num <= 1) {
		
        return 1;
			
    
		}   
    long fact = compute_factorial(num - 1, depth+1);
		
    System.out.println();
		
    return num * fact;
		 

	}


}