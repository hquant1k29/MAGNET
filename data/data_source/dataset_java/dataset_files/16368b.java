public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    Set<Integer> seen = new HashSet<>();
		
    int[] ret = new int[arr.length];
		
    int c= 0;
		
    for (int value : arr)  {
		
        if (!seen.contains(value))  {
			
            ret[c++] = value;
				
            seen.add(value);
				
        
			}
    
		}
    return Arrays.copyOf(ret, c);
		

	}


}