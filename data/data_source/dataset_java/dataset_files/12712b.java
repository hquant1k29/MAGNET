public class GPTCloneBench  {

public static int[] removeDuplicates(int[] arr)  {
	
    LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		
    for (int i : arr)  {
		
        set.add(i);
			
    
		}
    int[] result = new int[set.size()];
		
    int index = 0;
		
    for (int i : set) {
		
        result[index++] = i;
			
    
		}
    return result;
		

	}


}