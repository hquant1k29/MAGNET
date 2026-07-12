public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    long x = 123456789;
		
    long newX = x;
		
    int originalLog = (int) Math.floor (Math.log10 (x));
		
    long getRidOf = (long) Math.pow (10, originalLog);
		
    while (originalLog == Math.floor (Math.log10 (newX)))  {
		
        newX -= getRidOf;
			
    
		}
    System.out.println (newX);
		

	}


}