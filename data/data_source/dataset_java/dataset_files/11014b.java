public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    int[] ret = new int[arr.length];
		
    int j = 0;
		
    for (int i:arr)  {
		
        if (!contains(ret, i))  {
			
            ret[j] = i;
				
            j++;
				
        
			}
    
		}
    return Arrays.copyOf(ret, j);
		

	}


}