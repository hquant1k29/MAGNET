public class GPTCloneBench  {

    
 public static void main (String [] argv)  {
	
        final int x = 123456789;
		
        int newX = x;
		
        int last = 10;
		
        while (x > last)  {
		
            newX -= last;
			
            last *= 10;
			
        
		}
        System.out.println (newX);
		

	}


}