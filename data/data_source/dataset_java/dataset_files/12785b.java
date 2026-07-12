public class GPTCloneBench  {

 public static boolean twoDuplicates(int[] values)  {
	
    HashMap<Integer, Integer> map = new HashMap<>();
		
    for (int num : values)  {
		
        if (map.containsKey(num))  {
			
            return true;
				
        
			} else  {
			
            map.put(num, 1);
				
        
			}
    
		}
    return false;
		

	}


}