public class GPTCloneBench  {

public static void removeDuplicates(char[] str)  {
	
    int map = 0;
		
    str = Arrays.stream(str).filter(c ->  {
		
        if ((map & (1 << (c - 'a'))) > 0)  {
			
            return false;
				
        
			} else  {
			
            map |= 1 << (c - 'a');
				 
            return true;
				 
        
			}
    
		}).toArray();
		 

	}


}