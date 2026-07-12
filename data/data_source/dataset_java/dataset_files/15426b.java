public class GPTCloneBench  {

public static void removeDuplicates4 (char [] str)  {
	
    BitSet bits = new BitSet();
		
    for (int i = 0;
		 i < str.length;
		 i++)  {
		
        if (!bits.get(str[i]))  {
			
            bits.set(str[i]);
				
        
			} else  {
			
            str[i] = 0;
				
        
			}
    
		}

	}


}