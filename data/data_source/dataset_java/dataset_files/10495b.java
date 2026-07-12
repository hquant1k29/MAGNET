public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    int c = 0;
		 
    int[] ret = new int[arr.length];
		
    Set<Integer> seen = new HashSet<Integer>();
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        if(!seen.contains(arr[i]))  {
			
            ret[c] = arr[i];
				
            c++;
				
            seen.add(arr[i]);
				
        
			}
    
		}
    return Arrays.copyOf(ret, c);
		

	}


}