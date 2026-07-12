public class GPTCloneBench  {

public void printSquare (int min, int max)  {
	
    for (int i = max;
		
        i >= min;
		 i --)  {
		
        for (int j = i;
			
            j >= min;
			 j --)  {
			
            System.out.print (j);
				
        
			}
        for (int k = max;
			
            k > i;
			 k --)  {
			
            System.out.print (k);
				
        
			}
        System.out.println ();
			
    
		}

	}


}