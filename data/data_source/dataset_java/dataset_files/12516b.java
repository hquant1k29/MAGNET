public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    Set<Integer> set = new HashSet<Integer>();
		
    for (int i: arr)  {
		
        set.add(i);
			
    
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