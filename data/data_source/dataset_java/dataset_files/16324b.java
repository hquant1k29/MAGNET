public class GPTCloneBench  {

 public static boolean twoDuplicates(int[] values)  {
	
    HashMap<Integer, Integer> frq = new HashMap<>();
		
    for (int num : values)  {
		
        if (frq.containsKey(num))  {
			
            return true;
				
        
			} else  {
			
            frq.put(num, 1);
				
        
			}
    
		}
    return false;
		

	}


}