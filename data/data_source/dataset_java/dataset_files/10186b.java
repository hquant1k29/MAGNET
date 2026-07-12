public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    Set<Integer> set = new HashSet<Integer>();
		
    for (int i : arr)  {
		
        set.add(i);
			
    
		}
 
    int[] ret = new int[set.size()];
		
    Iterator<Integer> iterator = set.iterator();
		
    for (int i = 0;
		 iterator.hasNext();
		 i++)  {
		
        ret[i] = iterator.next();
			
    
		}
    return ret;
		

	}


}