public class GPTCloneBench  {

 public static boolean twoDuplicates(int[] values)  {
	
    HashSet<Integer> set = new HashSet<>();
		
    for (int num : values)  {
		
        if (set.contains(num))  {
			
            return true;
				
        
			} else  {
			
            set.add(num);
				
        
			}
    
		}
    return false;
		

	}


}