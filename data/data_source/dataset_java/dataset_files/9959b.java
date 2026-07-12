public class GPTCloneBench  {

 public void printSquare (int min, int max)  {
	
    for (int i = min;
		
    i <= max;
		 i ++)  {
		
        for (int j = min;
			
        j <= max;
			 j += 2)  {
			
            if(j < i)  {
				
                System.out.print (j);
					
            
				} else  {
				
                System.out.print (j + 1);
					
            
				}
        
			}
        System.out.println ();
			
    
		}

	}


}