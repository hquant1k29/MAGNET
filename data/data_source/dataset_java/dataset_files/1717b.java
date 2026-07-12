public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final int y = 987654321;
		
    int newY = y;
		
    final double originalLog = Math.floor (Math.log10 (y));
		
    final int getRidOf = (int) Math.pow (10, originalLog);
		
    while (originalLog == Math.floor (Math.log10 (newY)))  {
		
        newY -= getRidOf;
			
    
		}
    System.out.println (newY);
		

	}


}