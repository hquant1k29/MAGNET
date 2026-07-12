public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int count = 7;
		
    for (int i = 0;
		 i < count;
		 i ++)  {
		
        for (int j = 0;
			 j <= Math.abs(count / 2 - i);
			 j ++)  {
			
            System.out.print ("*");
				
        
			}
        System.out.println ();
			
    
		}

	}


}