public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    double x = 123456789;
		
    double newX = x;
		
    double originalLog = Math.floor (Math.log10 (x));
		
    double getRidOf = Math.pow (10, originalLog);
		
    while (originalLog == Math.floor (Math.log10 (newX)))  {
		
        newX -= getRidOf;
			
    
		}
    System.out.println (newX);
		

	}


}