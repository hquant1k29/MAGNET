public class GPTCloneBench  {

    
 public static void main (String [] argv)  {
	
        final int x = 123456789;
		
        int newX = x;
		
        int getRidOf = x % 10;
		
        while (x / 10 > 0)  {
		
            newX -= getRidOf;
			
            x = x / 10;
			
            getRidOf = x % 10;
			
        
		}
        System.out.println (newX);
		

	}


}