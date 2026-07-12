public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    LinkedHashSet<Integer> set = new LinkedHashSet<>();
		  
    for(int i:arr) {
		
        if(!set.contains(i)) {
			
            set.add(i);
				 
        
			}
    
		}
    int[] ret = new int[set.size()];
		
    Iterator<Integer> iter = set.iterator();
		 
    int c = 0;
		
    while (iter.hasNext())  {
		
        ret[c++] = iter.next();
			
    
		}
    return ret;
		

	}


}