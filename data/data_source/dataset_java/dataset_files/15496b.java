public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    HashSet<Integer> set = new HashSet<>();
		
    for (int i : arr) 
        set.add(i);
		
   
    int[] result = new int[set.size()];
		
    int ptr = 0;
		
    Iterator<Integer> iterator = set.iterator();
		
    while (iterator.hasNext() && ptr < result.length)  {
		
        result[ptr] = iterator.next();
			
        ptr++;
			
    
		}
    return result;
		

	}


}