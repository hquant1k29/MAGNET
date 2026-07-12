public class GPTCloneBench  {

public static void main (String [] args)  {
	
    for (int i = 0, n = 7;
		 i < n;
		 i ++)  {
		
        for (int j = 0;
			 j <= Math.abs(n / 2 - i);
			 j ++)  {
			
            System.out.print ("*");
				
        
			}
        System.out.println ();
			
    
		}

	}


}