public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final long c = 123456789;
		
    long newC = c;
		
    final double originalSqrt = Math.floor (Math.sqrt(c));
		
    final int getEliminated = (int) Math.pow (10, originalSqrt);
		
    while (originalSqrt == Math.floor (Math.sqrt(newC)))  {
		
    newC -= getEliminated;
			
    
		}
    System.out.println (newC);
		

	}


}