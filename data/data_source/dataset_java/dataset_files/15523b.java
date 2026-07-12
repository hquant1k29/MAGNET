public class GPTCloneBench  {

 public static boolean twoDuplicates(int[] values)  {
	
    HashSet<Integer> counts = new HashSet<>();
		
    for (int num : values)  {
		
        if (counts.contains(num))  {
			
            return true;
				
        
			} else  {
			
            counts.add(num);
				
        
			}
    
		}
    return false;
		

	}


}