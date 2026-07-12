public class GPTCloneBench  {

public static int[] removeDuplicates (int[] arr)  {
	
    int len = arr.length;
		
    Set<Integer> seen = new LinkedHashSet<>();
		
    for (int i = 0;
		 i < len;
		 i++) {
		
        seen.add(arr[i]);
			
    
		}
    int c = 0;
		
    int [] ret = new int [seen.size()];
		
    for (Integer x : seen) {
		
        ret[c] = x;
			
        c++;
			
    
		}
    return ret;
		

	}


}