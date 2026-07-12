public class GPTCloneBench  {

 public void printSquare (int min, int max)  {
	
    for (int i = (max - min);
		
    i >= 0;
		 i --)  {
		
        for (int j = max;
			
        j > (max - i);
			 j --)  {
			
            System.out.print (j);
				
        
			}
        for (int k = 0;
			
        k < i;
			 k ++)  {
			
            System.out.print (min + k);
				
        
			}
        System.out.println ();
			
    
		}

	}


}