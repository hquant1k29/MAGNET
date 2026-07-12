public class GPTCloneBench  {

public static boolean twoDuplicates (int [] values)  {
	
    for (int i = 0;
		
    i < values.length;
		 i ++)  {
		
        int counter = 0;
			
        int j = i + 1;
			
        do  {
			
            if (values [i] == values [j])  {
				
                counter ++;
					
            
				}
            if (counter == 2) return true;
				
            j ++;
				
        
			} while (j < values.length);
			
    
		}
    return false;
		

	}


}