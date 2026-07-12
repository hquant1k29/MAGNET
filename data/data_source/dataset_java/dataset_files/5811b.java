public class GPTCloneBench  {

public static boolean twoDuplicates (int [] values)  {
	
    for (int i = 0;
		 i < values.length;
		 i ++)  {
		
        int counter = 0;
			
        for (int z = 0;
			 z < values.length;
			 z ++)  {
			
            if (values [i] == values [z] && z != i)  {
				
                counter ++;
					
                if (counter == 2) return true;
					
            
				}
        
			}
    
		}
    return false;
		

	}


}