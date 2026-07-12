public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    Set<Integer> set = new TreeSet<Integer>();
		
    for (int i : arr)  {
		
        set.add(i);
			
    
		}
 
    int[] res = new int[set.size()];
		
    Iterator<Integer> iterator = set.iterator();
		
    for (int i = 0;
		 iterator.hasNext();
		 i++)  {
		
        res[i] = iterator.next();
			
    
		}
    return res;
		

	}


}